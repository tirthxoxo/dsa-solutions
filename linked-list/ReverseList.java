// LeetCode 206. Reverse Linked List — iterative O(n)
class ListNode{int val;ListNode next;ListNode(int v){val=v;}}
public class ReverseList{public ListNode reverseList(ListNode head){ListNode prev=null;while(head!=null){ListNode n=head.next;head.next=prev;prev=head;head=n;}return prev;}}
