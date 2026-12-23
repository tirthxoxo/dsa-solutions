// LeetCode 141. Linked List Cycle — Floyd tortoise/hare O(n), O(1) space
public class HasCycle{public boolean hasCycle(ListNode head){ListNode s=head,f=head;while(f!=null&&f.next!=null){s=s.next;f=f.next.next;if(s==f)return true;}return false;}}
