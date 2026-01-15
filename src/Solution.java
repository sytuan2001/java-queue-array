public class Solution {

    Queue queue = new Queue();

    // Thêm phần tử vào queue
    public void enQueue(int value) {
        Node newNode = new Node(value);

        // Queue rỗng
        if (queue.front == null) {
            queue.front = queue.rear = newNode;
            queue.rear.link = queue.front; // tạo vòng
        } else {
            queue.rear.link = newNode;
            queue.rear = newNode;
            queue.rear.link = queue.front; // giữ vòng
        }
    }

    // Lấy phần tử khỏi queue
    public Integer deQueue() {
        // Queue rỗng
        if (queue.front == null) {
            return null;
        }

        int value;

        // Chỉ có 1 phần tử
        if (queue.front == queue.rear) {
            value = queue.front.data;
            queue.front = queue.rear = null;
        } else {
            value = queue.front.data;
            queue.front = queue.front.link;
            queue.rear.link = queue.front;
        }

        return value;
    }

    // Hiển thị queue
    public void displayQueue() {
        if (queue.front == null) {
            System.out.println("Queue is empty");
            return;
        }

        Node temp = queue.front;
        System.out.print("Queue: ");

        do {
            System.out.print(temp.data + " ");
            temp = temp.link;
        } while (temp != queue.front);

        System.out.println();
    }
}
