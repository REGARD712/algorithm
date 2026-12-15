/**
 * https://leetcode.cn/problems/reverse-linked-list/
 * 反转链表
 * 时间复杂度：O(n)
 * 空间复杂度：O(1)
 *
 * @ClassName: ReverseList
 * @Author: JacksonLee
 * @Date: 2026/12/15
 */

class ListNode {
    int val;

    ListNode next;

    public ListNode() {}

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class ReverseList {

    /**
     * 虚拟节点+头插法
     *
     * @param head 输入的链表头节点
     * @return ListNode
     */
    public ListNode reverseList(ListNode head) {
        // 边界情况
        if (head == null) {
            return head;
        }

        // 引入虚拟头节点
        ListNode newHead = new ListNode();

        // 遍历链表并反转
        ListNode cur = head;
        ListNode nextNode = cur.next;

        while (cur != null) {
            cur.next = newHead.next;
            newHead.next = cur;
            cur = nextNode;
            if (nextNode != null) {
                nextNode = cur.next;
            }
        }

        // 返回结果
        return newHead.next;
    }

}
