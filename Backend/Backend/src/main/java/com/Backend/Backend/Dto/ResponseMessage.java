package com.Backend.Backend.Dto;

public enum ResponseMessage {

    SUCCESSFULLY_SAVED("Successfully Saved"),
    SUCCESSFULLY_UPDATED("Successfully Updated"),
    SUCCESSFULLY_DELETED("Successfully Deleted"),
    SUCCESSFULLY_APPROVED("Successfully Approved"),
    SUCCESSFULLY_REJECTED("Successfully Rejected"),
    SUCCESSFULLY_VERIFIED("Successfully Verified"),
    SUCCESSFULLY_COMPLETED("Successfully Completed"),
    SUCCESSFULLY_GENERATED("Successfully Generated"),
    SUCCESSFULLY_SUBMITTED("Successfully Submitted"),
    SUCCESSFULLY_DISPATCHED("Successfully Dispatched"),
    // ENTITY_NOT_UPDATED("%s Not Found"),
    ENTITY_RETRIEVED_SUCCESS("Object Retrieved Successfully"),

    ERROR_MESSAGE("Some Thing Wrong"),
    NOT_FOUND("Entity Not Found"),
    UN_AUTHORIZED_ACCESS("Un-authorized access"),
    SESSION_EXPIRED("Session expired"),
    ALREADY_EXIST("Already Exist!"),
    PURPOSE_CODE_EMPTY("Purpose Code Cannot be empty!"),
    NO_DATA_AVAILABLE("No Data Available"),
    DATA_AVAILABLE("Data Available"),
    TEST_MESSAGE_FOR_TRC("New Bp Report Test Message"),
    SAME_RANK_LEVEL_VALUE("Same rank level cannot be assigned multiple times."),
    UPDATE_RANK_WITH_PAST_DATES("Updating ranks with past dates is not allowed"),
    DOWNGRADE_RANK_WITH_NEW_DATES("You are already holding an upgraded rank."),
    CUSTOM_MESSAGE("Custom Message."); // Used for dynamic messages("You are already holding an upgraded rank.");

    private final String LABEL;

    ResponseMessage(final String LABEL) {
        this.LABEL = LABEL;
    }

    @Override
    public String toString() {
        return LABEL;
    }
}
