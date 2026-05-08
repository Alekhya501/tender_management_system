package com.hackathon.entity;

public sealed interface BidState {
    String name();

    record Created() implements BidState {
        @Override
        public String name() {
            return "CREATED";
        }
    }

    record Submitted() implements BidState {
        @Override
        public String name() {
            return "SUBMITTED";
        }
    }

    record Locked() implements BidState {
        @Override
        public String name() {
            return "LOCKED";
        }
    }

    record Opened() implements BidState {
        @Override
        public String name() {
            return "OPENED";
        }
    }

    record Evaluated() implements BidState {
        @Override
        public String name() {
            return "EVALUATED";
        }
    }

    record Accepted() implements BidState {
        @Override
        public String name() {
            return "ACCEPTED";
        }
    }

    record Rejected() implements BidState {
        @Override
        public String name() {
            return "REJECTED";
        }
    }
}
