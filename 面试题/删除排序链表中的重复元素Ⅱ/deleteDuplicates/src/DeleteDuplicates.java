/**
 * https://leetcode.cn/problems/remove-duplicates-from-sorted-list-ii/
 * 删除排序链表中的重复元素Ⅱ
 *
 * @ClassName: DeleteDuplicates
 * @Author: JacksonLee
 * @Date: 2026/12/16
 */
public class DeleteDuplicates {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int x) { val = x; }
        ListNode(int x, ListNode next) { val = x; this.next = next; }
    }

    /**
     * 双指针
     * 时间复杂度：O(n)
     * 空间复杂度：O(1)
     *
     * @param head 链表头节点
     * @return ListNode
     */
    public ListNode deleteDuplicates(ListNode head) {
        ListNode newHead = new ListNode();
        newHead.next = head;
        ListNode curNode = newHead;

        // 循环并比较curNode的下一个节点和下下一个节点是否相同
        while (curNode.next != null && curNode.next.next != null) {
            int val = curNode.next.val;
            if (val == curNode.next.next.val) {
                // 将相同的节点全部删除
                while (curNode.next != null && curNode.next.val == val) {
                    curNode.next = curNode.next.next;
                }
            } else {
                curNode = curNode.next;
            }
        }

        // 返回结果
        return newHead.next;
    }

}
