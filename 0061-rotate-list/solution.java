/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
    int length = 0;
ListNode temp = head;
if (head == null || head.next == null) {
    return head;
}

while (temp != null) {
    length++;
    temp = temp.next;
}
int len=k%length;
if(len==0){
    return head;
}
ListNode head1=head;
ListNode tail1;
ListNode head2;
ListNode tail2;
temp=head;
int moves=length-len-1;
int count=1;
while(count<=moves){
    temp=temp.next;
    count++;
}
head2=temp.next;
tail1=temp;
tail1.next=null;
temp=head2;
while(temp.next!=null){
    temp=temp.next;
}
tail2=temp;
tail2.next=head1;
head1=head2;
return head2;
        
    }
}
