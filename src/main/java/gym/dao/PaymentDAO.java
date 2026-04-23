package gym.dao;

import gym.model.Payment;
import java.util.List;

/**
 * DAO interface for Payment entity.
 * Demonstrates ABSTRACTION — hides database implementation details.
 */
public interface PaymentDAO {

    /** Record a new payment */
    void addPayment(Payment payment);

    /** Update payment status */
    void updatePayment(Payment payment);

    /** Get payments for a specific member */
    List<Payment> getPaymentsByMember(int memberId);

    /** Get all payment records (with member names via JOIN) */
    List<Payment> getAllPayments();

    /** Get total revenue (sum of all 'Paid' payments) */
    double getTotalRevenue();

    /** Get total pending amount */
    double getTotalPending();
}
