package com.example.backend.dto;

public class CarrierRequest {

    private String carrierName;
    private String carrierAddress;
    private String phone;

    private int discountPercentageThirtyDaysAdvanceBooking;
    private int discountPercentageSixtyDaysAdvanceBooking;
    private int discountPercentageNinetyDaysAdvanceBooking;

    private int silverUserDiscount;
    private int goldUserDiscount;
    private int platinumUserDiscount;

    private int refundPercentageWithin24Hrs;
    private int refundPercentage24To48Hrs;
    private int refundPercentage48To72Hrs;
    private int refundPercentageAbove72Hrs;

    // --- Getters and Setters ---

    public String getCarrierName() {
        return carrierName;
    }

    public void setCarrierName(String carrierName) {
        this.carrierName = carrierName;
    }

    public String getCarrierAddress() {
        return carrierAddress;
    }

    public void setCarrierAddress(String carrierAddress) {
        this.carrierAddress = carrierAddress;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getDiscountPercentageThirtyDaysAdvanceBooking() {
        return discountPercentageThirtyDaysAdvanceBooking;
    }

    public void setDiscountPercentageThirtyDaysAdvanceBooking(int discountPercentageThirtyDaysAdvanceBooking) {
        this.discountPercentageThirtyDaysAdvanceBooking = discountPercentageThirtyDaysAdvanceBooking;
    }

    public int getDiscountPercentageSixtyDaysAdvanceBooking() {
        return discountPercentageSixtyDaysAdvanceBooking;
    }

    public void setDiscountPercentageSixtyDaysAdvanceBooking(int discountPercentageSixtyDaysAdvanceBooking) {
        this.discountPercentageSixtyDaysAdvanceBooking = discountPercentageSixtyDaysAdvanceBooking;
    }

    public int getDiscountPercentageNinetyDaysAdvanceBooking() {
        return discountPercentageNinetyDaysAdvanceBooking;
    }

    public void setDiscountPercentageNinetyDaysAdvanceBooking(int discountPercentageNinetyDaysAdvanceBooking) {
        this.discountPercentageNinetyDaysAdvanceBooking = discountPercentageNinetyDaysAdvanceBooking;
    }

    public int getSilverUserDiscount() {
        return silverUserDiscount;
    }

    public void setSilverUserDiscount(int silverUserDiscount) {
        this.silverUserDiscount = silverUserDiscount;
    }

    public int getGoldUserDiscount() {
        return goldUserDiscount;
    }

    public void setGoldUserDiscount(int goldUserDiscount) {
        this.goldUserDiscount = goldUserDiscount;
    }

    public int getPlatinumUserDiscount() {
        return platinumUserDiscount;
    }

    public void setPlatinumUserDiscount(int platinumUserDiscount) {
        this.platinumUserDiscount = platinumUserDiscount;
    }

    public int getRefundPercentageWithin24Hrs() {
        return refundPercentageWithin24Hrs;
    }

    public void setRefundPercentageWithin24Hrs(int refundPercentageWithin24Hrs) {
        this.refundPercentageWithin24Hrs = refundPercentageWithin24Hrs;
    }

    public int getRefundPercentage24To48Hrs() {
        return refundPercentage24To48Hrs;
    }

    public void setRefundPercentage24To48Hrs(int refundPercentage24To48Hrs) {
        this.refundPercentage24To48Hrs = refundPercentage24To48Hrs;
    }

    public int getRefundPercentage48To72Hrs() {
        return refundPercentage48To72Hrs;
    }

    public void setRefundPercentage48To72Hrs(int refundPercentage48To72Hrs) {
        this.refundPercentage48To72Hrs = refundPercentage48To72Hrs;
    }

    public int getRefundPercentageAbove72Hrs() {
        return refundPercentageAbove72Hrs;
    }

    public void setRefundPercentageAbove72Hrs(int refundPercentageAbove72Hrs) {
        this.refundPercentageAbove72Hrs = refundPercentageAbove72Hrs;
    }
}
