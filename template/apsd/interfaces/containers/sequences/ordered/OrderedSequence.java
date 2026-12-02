package apsd.interfaces.containers.sequences.ordered;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ordered.OrderedIterableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.sequences.Sequence;

/** Interface: Sequence & OrderedIterableContainer. */
public interface OrderedSequence<T extends OrderedSequence<T, Data>, Data extends Comparable<? super Data>> extends Sequence<T, Data>, OrderedIterableContainer<T, Data>{
  // Must extend Sequence and OrderedIterableContainer.
  // T must have a recursive bound.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Specific member functions of OrderedSequence                             */
  /* ************************************************************************ */

  // SearchPredecessor
	default public Natural SearchPredecessor(Data dat) {
		if(dat==null)return null;
		long pos=-1;
		Data bst=null;
		ForwardIterator<Data> itr=FIterator();
		long idx=0;
		while(itr.IsValid()) {
			Data cur=itr.DataNNext();
			if(cur!=null&&cur.compareTo(dat)<0&&(bst==null||cur.compareTo(bst)>0)) {
				bst=cur;
				pos=idx;
			}
			idx++;
		}
		return (pos==-1)?null:Natural.Of(pos);
	}
	
  // SearchSuccessor
	default public Natural SearchSuccessor(Data dat) {
		if(dat==null)return null;
		long pos=-1;
		Data bst=null;
		ForwardIterator<Data> itr=FIterator();
		long idx=0;
		while(itr.IsValid()) {
			Data cur=itr.DataNNext();
			if(cur!=null&&cur.compareTo(dat)>0&&(bst==null||cur.compareTo(bst)<0)) {
				bst=cur;
				pos=idx;
			}
			idx++;
		}
		return (pos==-1)?null:Natural.Of(pos);
	}

}
