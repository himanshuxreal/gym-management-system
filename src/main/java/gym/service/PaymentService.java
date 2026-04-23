package gym.service;

import gym.dao.PaymentDAO;
import gym.dao.PaymentDAOImpl;
import gym.model.Payment;
import java.util.List;

/**
 * Service layer for Payment operations.
 * Validates payment data and provides revenue calculations.
 */
public class PaymentService {

    private final PaymentDAO paymentDAO;

    public PaymentService() {
        this.paymentDAO = new PaymentDAOImpl();
    }

    public void addPayment(Payment payment) {
        validatePayment(payment);
        paymentDAO.addPayment(payment);
    }

    public void updatePayment(Payment payment) {
        validatePayment(payment);
        paymentDAO.updatePayment(payment);
    }

    public List<Payment> getPaymentsByMember(int memberId) {
        return paymentDAO.getPaymentsByMember(memberId);
    }

    public List<Payment> getAllPayments() {
        return paymentDAO.getAllPayments();
    }

    public double getTotalRevenue() {
        return paymentDAO.getTotalRevenue();
    }

    public double getTotalPending() {
        return paymentDAO.getTotalPending();
    }

    /** Validate payment data */
    private void validatePayment(Payment payment) {
        if (payment.getMemberId() <= 0) {
            throw new IllegalArgumentException("Please select a member.");
        }
        if (payment.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }
        if (payment.getDate() == null || payment.getDate().trim().isEmpty()) {
            throw new IllegalArgumentException("Please enter a valid date (YYYY-MM-DD).");
        }
        if (!payment.getDate().matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new IllegalArgumentException("Date must be in YYYY-MM-DD format.");
        }
        if (payment.getStatus() == null ||
            (!payment.getStatus().equals("Paid") && !payment.getStatus().equals("Pending"))) {
            throw new IllegalArgumentException("Status must be 'Paid' or 'Pending'.");
        }
    }
}
