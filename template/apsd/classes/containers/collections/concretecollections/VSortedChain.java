package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.VChainBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.ordered.SortedChain;

/** Object: Concrete set implementation via (dynamic circular) vector. */
public class VSortedChain<Data extends Comparable<? super Data>> extends VChainBase<VSortedChain<Data>, Data> implements SortedChain<VSortedChain<Data>, Data>  {
  // Must extend VChainBase.
  // Must implement SortedChain.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // VSortedChain()
	public VSortedChain() {}
	
  // VSortedChain(TraversableContainer<?, Data> con)
	 public VSortedChain(TraversableContainer<?, Data> con) { super(con); }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Empty
	 @Override
	  public VSortedChain<Data> Empty() { return new VSortedChain<>(); }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableContainer              */
  /* ************************************************************************ */

  // Insert
	 @Override
	  public boolean Insert(Data dat) {
	    if (dat == null) return false;
	    Natural pos = SearchSuccessor(dat);
	    vec.InsertAt(dat, (pos == null) ? vec.Size() : pos);
	    return true;
	  }

  /* ************************************************************************ */
  /* Override specific member functions from Chain                            */
  /* ************************************************************************ */

  // InsertIfAbsent
	 @Override
	  public boolean InsertIfAbsent(Data dat) {
		    if (dat == null) return false;
		    Natural prd = SearchPredecessor(dat);
		    long idx = (prd == null) ? 0L : prd.ToLong() + 1;
		    if (idx < vec.Size().ToLong() && vec.GetAt(Natural.Of(idx)).compareTo(dat) == 0) {
		      return false;
		    }
		    vec.InsertAt(dat, Natural.Of(idx));
		    return true;
		  }

		  
  // RemoveOccurrences
	 @Override
		  public void RemoveOccurrences(Data dat) {
		    if (dat == null) return;
		    Natural prd = SearchPredecessor(dat);
		    long srt = (prd == null) ? 0L : prd.ToLong() + 1;
		    Natural suc = SearchSuccessor(dat);
		    long end = (suc == null) ? vec.Size().ToLong() : suc.ToLong();
		    long num = end - srt;
		    if (num > 0) {
		      if (end < vec.Size().ToLong()) {
		        vec.ShiftLeft(Natural.Of(end), Natural.Of(num));
		      }
		      vec.Reduce(Natural.Of(num));
		    }
		  }
}
