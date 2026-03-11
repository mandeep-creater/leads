package com.lead.enums;



public enum Status {
    ACTIVE,
    TERMINATED,
    NOTICE_PERIOD;

//    @JsonCreator
//    public static Status fromString(String key) {
//        if (key == null) return null;
//        try {
//            return Status.valueOf(key.toUpperCase()); // convert user input to uppercase
//        } catch (IllegalArgumentException e) {
//            throw new IllegalArgumentException("Invalid status: " + key);
//        }
//    }
}
