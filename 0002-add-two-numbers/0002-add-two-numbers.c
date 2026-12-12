struct ListNode* addTwoNumbers(struct ListNode* l1, struct ListNode* l2) {
    struct ListNode dummy;          // placeholder head, so no special case for the first node
    struct ListNode *tail = &dummy;
    dummy.next = NULL;
    int carry = 0;

    while (l1 != NULL || l2 != NULL || carry != 0) {
        int sum = carry;
        if (l1 != NULL) { sum += l1->val; l1 = l1->next; }
        if (l2 != NULL) { sum += l2->val; l2 = l2->next; }

        struct ListNode *node = (struct ListNode*)malloc(sizeof(struct ListNode));
        node->val  = sum % 10;
        node->next = NULL;
        carry      = sum / 10;

        tail->next = node;          // link the new node
        tail       = node;          // move the tail forward
    }
    return dummy.next;
}