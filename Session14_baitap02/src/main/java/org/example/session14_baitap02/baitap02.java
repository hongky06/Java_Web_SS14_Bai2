package org.example.session14_baitap02;

public class baitap02 {
    public void cancelOrder(Long orderId) {

        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction(); // bắt đầu transaction

            Order order = session.get(Order.class, orderId);
            if (order == null) {
                throw new Exception("Đơn hàng không tồn tại!");
            }

            // Bước 1: Hủy đơn hàng
            order.setStatus("CANCELLED");
            session.update(order);

            // Bước 2: Hoàn kho
            Product product = session.get(Product.class, order.getProductId());
            if (product == null) {
                throw new Exception("Sản phẩm không tồn tại!");
            }

            product.setStock(product.getStock() + order.getQuantity());
            session.update(product);

            tx.commit(); // xác nhận toàn bộ thay đổi

        } catch (Exception e) {

            if (tx != null) {
                tx.rollback(); // rollback nếu có lỗi
            }

            System.out.println("Lỗi: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}
