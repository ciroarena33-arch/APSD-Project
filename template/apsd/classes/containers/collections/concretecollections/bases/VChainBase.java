package apsd.classes.containers.collections.concretecollections.bases;

import apsd.classes.containers.sequences.DynCircularVector;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.sequences.DynVector;
import apsd.interfaces.traits.Predicate;

/** Object: Abstract list base implementation on (dynamic circular) vector. */
abstract public class VChainBase<T extends VChainBase<T, Data>, Data> implements Chain<T, Data> {
  // Must implement Chain.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // protected DynVector<?, Data> vec = new DynCircularVector<>();
	  protected DynVector<?, Data> vec = new DynCircularVector<>();

  // VChainBase()
	  public VChainBase() {}

  // VChainBase(TraversableContainer<?, Data> con)
	  public VChainBase(TraversableContainer<?, Data> con) { AllInserted(con); }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size
	  @Override
	  public Natural Size() { return vec.Size(); }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

  // Clear
	  @Override
	  public void Clear() { vec.Clear(); }

  /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */

  // FIterator
	  @Override
	  public ForwardIterator<Data> FIterator() { return vec.FIterator(); }

  // BIterator
	  @Override
	  public BackwardIterator<Data> BIterator() { return vec.BIterator(); }


  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // GetAt
	  @Override
	  public Data GetAt(Natural pos) {
	    return vec.GetAt(pos);
	  }
	  
  // SubSequence
	  @Override
	  public T SubSequence(Natural from, Natural to) {
	    T chn = Empty();
	    chn.vec = vec.SubSequence(from, to);
	    return chn;
	  }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableAtSequence              */
  /* ************************************************************************ */

  // AtNRemove
	  @Override
	  public Data AtNRemove(Natural pos) {
	    return vec.AtNRemove(pos);
	  }

  /* ************************************************************************ */
  /* Override specific member functions from Collection                       */
  /* ************************************************************************ */

  // Filter
	  @Override
	  public boolean Filter(Predicate<Data> fun) {
	    long del = 0;
	    if (fun != null) {
	      MutableForwardIterator<Data> wrt = vec.FIterator();
	      for (; wrt.IsValid(); wrt.Next()) {
	        if (!fun.Apply(wrt.GetCurrent())) {
	          del++;
	          wrt.SetCurrent(null);
	        }
	      }
	      if (del > 0) {
	        wrt.Reset();
	        MutableForwardIterator<Data> rdr = vec.FIterator();
	        for (; rdr.IsValid(); rdr.Next()) {
	          if (rdr.GetCurrent() != null) {
	            Data dat = rdr.GetCurrent();
	            rdr.SetCurrent(null);
	            wrt.SetCurrent(dat);
	            wrt.Next();
	          }
	        }
	        vec.Reduce(Natural.Of(del));
	      }
	    }
	    return (del > 0);
	  }

}
