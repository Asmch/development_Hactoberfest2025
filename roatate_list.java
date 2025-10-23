class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        ListNode temp=head;
        if(head==null||head.next==null||k==0)
        {
            return head;
        }
        int count=1;
        ListNode tail=head;
        while(tail.next!=null)
        {
            tail=tail.next;
            count++;
        }
        if(k%count==0)
        {
            return head;
        }
        tail.next=head;
        k=k%count;
        int n=count-k;
        ListNode nt=head;
        for(int i=1;i<n;i++)
        {
            nt=nt.next;
        }
        ListNode newhead=nt.next;
        nt.next=null;
        return newhead;
    }
}
