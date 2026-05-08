package com.hackathon.entity;

public sealed interface TenderState permits Draft, Published, Open, Closed, Evaluation, Awarded, Cancelled {
    String getState();
}

record Draft() implements TenderState {
    @Override
    public String getState() {
        return "DRAFT";
    }
}

record Published() implements TenderState {
    @Override
    public String getState() {
        return "PUBLISHED";
    }
}

record Open() implements TenderState {
    @Override
    public String getState() {
        return "OPEN";
    }
}

record Closed() implements TenderState {
    @Override
    public String getState() {
        return "CLOSED";
    }
}

record Evaluation() implements TenderState {
    @Override
    public String getState() {
        return "EVALUATION";
    }
}

record Awarded() implements TenderState {
    @Override
    public String getState() {
        return "AWARDED";
    }
}

record Cancelled() implements TenderState {
    @Override
    public String getState() {
        return "CANCELLED";
    }
}
