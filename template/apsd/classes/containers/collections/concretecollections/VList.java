package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.VChainBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;

/** Object: Concrete list implementation on (dynamic circular) vector. */
public class VList<Data> extends VChainBase<VList<Data>, Data> implements List<VList<Data>, Data> {
  // Must extend VChainBase.
  // Must implement List.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // VList()
	  public VList() {}

  // VList(TraversableContainer<?, Data> con)
	  public VList(TraversableContainer<?, Data> con) { super(con); }


  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Empty
	  @Override
	  public VList<Data> Empty() { return new VList<>(); }

  /* ************************************************************************ */
  /* Override specific member functions from MutableIterableContainer         */
  /* ************************************************************************ */

  // FIterator
	  protected class ListFIterator implements MutableForwardIterator<Data> {

		    protected final MutableForwardIterator<Data> itr = vec.FIterator();

		    @Override
		    public boolean IsValid() { return itr.IsValid(); }

		    @Override
		    public void Reset() { itr.Reset(); }

		    @Override
		    public Data GetCurrent() { return itr.GetCurrent(); }

		    @Override
		    public void SetCurrent(Data dat) {
		      if (dat == null) return;
		      itr.SetCurrent(dat);
		    }

		    @Override
		    public void Next() { itr.Next(); }

		    @Override
		    public Data DataNNext() { return itr.DataNNext(); }

		  }

	  @Override
	  public MutableForwardIterator<Data> FIterator() { return new ListFIterator(); }

	  // BIterator  
	  protected class ListBIterator implements MutableBackwardIterator<Data> {

	    protected final MutableBackwardIterator<Data> itr = vec.BIterator();

	    @Override
	    public boolean IsValid() { return itr.IsValid(); }

	    @Override
	    public void Reset() { itr.Reset(); }

	    @Override
	    public Data GetCurrent() { return itr.GetCurrent(); }

	    @Override
	    public void SetCurrent(Data dat) {
	      if (dat == null) return;
	      itr.SetCurrent(dat);
	    }

	    @Override
	    public void Prev() { itr.Prev(); }

	    @Override
	    public Data DataNPrev() { return itr.DataNPrev(); }
	  }
	  
	    @Override
	    public MutableBackwardIterator<Data> BIterator() { return new ListBIterator(); }
	    
  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */

  // SetAt
	    @Override
	    public void SetAt(Data dat, Natural pos) {
	      if (dat == null) return;
	      vec.SetAt(dat, pos);
	    }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableAtSequence             */
  /* ************************************************************************ */

  // InsertAt
	    @Override
	    public void InsertAt(Data dat, Natural pos) {
	      if (dat == null) return;
	      vec.InsertAt(dat, pos);
	    }

}
