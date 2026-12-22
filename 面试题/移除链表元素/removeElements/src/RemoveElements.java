/**
 * https://leetcode.cn/problems/remove-linked-list-elements/
 * 移除链表元素
 *
 * @ClassName: RemoveElements
 * @Author: JacksonLee
 * @Date: 2026/12/22
 */
public class RemoveElements {

    static class ListNode {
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

    /**
     * 尾插法
     * 时间复杂度: O(n)
     * 空间复杂度: O(1)
     *
     * @param head 链表头节点
     * @param val  移除的值
     * @return ListNode
     */
    public ListNode removeElements(ListNode head, int val) {
        // 边界情况
        if (head == null) {
            return head;
        }

        // 引入虚拟头节点
        ListNode newHead = new ListNode();
        // 指向结果链表的尾节点
        ListNode tail = newHead;
        // 指向尾节点的前一个结点
        ListNode prevNode = newHead;

        // 遍历链表,移除值等于val的节点
        tail.next = head;
        while (tail != null) {
            if (tail.val == val) {
                prevNode.next = tail.next;
            } else {
                prevNode = tail;
            }
            tail = tail.next;
        }

        // 返回结果
        return newHead.next;
    }

}
