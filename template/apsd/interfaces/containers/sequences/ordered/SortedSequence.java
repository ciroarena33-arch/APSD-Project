package apsd.interfaces.containers.sequences.ordered;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ordered.SortedIterableContainer;

/** Interface: OrderedSequence & SortedIterableContainer. */
public interface SortedSequence<T extends SortedSequence<T,Data>, Data extends Comparable<? super Data>> extends OrderedSequence<T,Data>, SortedIterableContainer<T,Data>{
  // Must extend OrderedSequence and SortedIterableContainer.
  // T must have a recursive bound.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Override specific member functions from MembershipContainer              */
  /* ************************************************************************ */

  // Exists
	@Override
	default boolean Exists(Data dat) {
		return(Search(dat)!=null);
	}

  /* ************************************************************************ */
  /* Override specific member functions from OrderedContainer                 */
  /* ************************************************************************ */

  // Min
	@Override
	  default Data Min() {
	    return IsEmpty() ? null : GetFirst();
	  }
	
  // Max
	@Override
	  default Data Max() {
	    return IsEmpty() ? null : GetLast();
	  }
	
  // Predecessor
	@Override
	  default Data Predecessor(Data dat) {
	    Natural pos = SearchPredecessor(dat);
	    return (pos == null) ? null : GetAt(pos);
	  }
	
  // Successor
	@Override
	  default Data Successor(Data dat) {
	    Natural pos = SearchSuccessor(dat);
	    return (pos == null) ? null : GetAt(pos);
	  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // Search
	@Override
	  default Natural Search(Data dat) {
	    if (dat == null) return null;
	    long left = 0;
	    long right = Size().ToLong() - 1;
	    while (left <= right) {
	      long mid = (left + right) / 2;
	      Natural natmid = Natural.Of(mid);
	      Data elm = GetAt(natmid);
	      int cmp = elm.compareTo(dat);
	      if (cmp == 0) {
	        return natmid;
	      } else if (cmp < 0) {
	        left = mid + 1;
	      } else {
	        right = mid - 1;
	      }
	    }
	    return null;
	  }

  /* ************************************************************************ */
  /* Override specific member functions from OrderedSequence                  */
  /* ************************************************************************ */

  // SearchPredecessor
	@Override
	  default Natural SearchPredecessor(Data dat) {
	    if (dat == null) return null;
	    long prd = -1;
	    long left = 0;
	    long right = Size().ToLong() - 1;
	    while (left <= right) {
	      long mid = (left + right) / 2;
	      Natural natmid = Natural.Of(mid);
	      Data elm = GetAt(natmid);
	      int cmp = elm.compareTo(dat);
	      if (cmp < 0) {
	        prd = mid;
	        left = mid + 1;
	      } else {
	        right = mid - 1;
	      }
	    }
	    return (prd > -1) ? Natural.Of(prd) : null;
	  }
	
  // SearchSuccessor
	@Override
	  default Natural SearchSuccessor(Data dat) {
	    if (dat == null) return null;
	    long suc = -1;
	    long left = 0;
	    long right = Size().ToLong() - 1;
	    while (left <= right) {
	      long mid = (left + right) / 2;
	      Natural natmid = Natural.Of(mid);
	      Data elm = GetAt(natmid);
	      int cmp = elm.compareTo(dat);
	      if (cmp > 0) {
	        suc = mid;
	        right = mid - 1;
	      } else {
	        left = mid + 1;
	      }
	    }
	    return (suc > -1) ? Natural.Of(suc) : null;
	  }

}
