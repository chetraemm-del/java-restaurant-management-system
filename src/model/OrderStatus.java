package model;

// កំណត់ស្ថានភាពរបស់ Order
public enum OrderStatus {

    PENDING,    // កំពុងរង់ចាំ
    PREPARING,  // កំពុងរៀបចំអាហារ
    COMPLETED,  // បានបញ្ចប់
    CANCELLED   // បានលុបចោល
}