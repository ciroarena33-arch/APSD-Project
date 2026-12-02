package apsd.interfaces.containers.collections.ordered;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.sequences.ordered.SortedRemovableAtSequence;

public interface SortedChain<T extends SortedChain<T,Data>, Data extends Comparable<? super Data>> extends OrderedChain<T,Data>, SortedRemovableAtSequence<T,Data>{
  // Must extend OrderedChain and SortedRemovableAtSequence.
  // T must have a recursive bound.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Specific member functions of SortedChain                                 */
  /* ************************************************************************ */

  // Intersection
	default void Intersection(SortedChain<?, Data> chn) {
	    if (chn != null && this != chn) {
	      Natural i = Natural.ZERO;
	      Natural j = Natural.ZERO;
	      while (i.compareTo(Size()) < 0 && j.compareTo(chn.Size()) < 0) {
	        int cmp = GetAt(i).compareTo(chn.GetAt(j));
	        if (cmp < 0) {
	          RemoveAt(i);
	        } else if (cmp > 0) {
	          j = j.Increment();
	        } else {
	          i = i.Increment();
	          j = j.Increment();
	        }
	      }
	      while (i.compareTo(Size()) < 0) {
	        RemoveAt(i);
	      }
	    }
	  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // Search
	@Override
	  default Natural Search(Data dat) {
	    return SortedRemovableAtSequence.super.Search(dat);
	  }
	
}
