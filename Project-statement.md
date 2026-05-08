Smart Online Tenders & Procurement Management System
Overview
You are required to design and develop an Online Tenders Backend System using:
Java 25 (advanced features mandatory)
Spring Boot + Spring GraphQL
Maven (mandatory build tool) 
JWT Token Authentication (Spring Security)
MySQL (Relational Database)
The system simulates a real-world e-procurement platform handling:
Tender publishing & lifecycle
Vendor registration & qualification
Bid submission & evaluation
Reverse auctions
Contract awarding
Compliance & audit
Financial evaluation

Architecture Requirements
Maven multi-module architecture
MySQL with strong ACID transactions
Secure bid encryption
Time-sensitive workflows (deadlines)
High auditability

Security
JWT Token
Roles:
VENDOR
PROCUREMENT_OFFICER
EVALUATOR
AUDITOR
ADMIN

Java 25 Features
Records → GraphQL DTOs
Sealed Classes → Tender/Bid states
Pattern Matching (switch/instanceof)
Virtual Threads → concurrent bid processing
Structured Concurrency → evaluation workflows
String Templates (preview)
Advanced Streams

Functional Requirements (Action-Based Modules + GraphQL)
All APIs must be exposed via GraphQL (Queries + Mutations + Subscriptions)
Modules are defined using action-oriented capabilities (verbs)

Module 1: Create & Manage Tenders
Mutations:
createTender
updateTender
publishTender
cancelTender
extendTenderDeadline
cloneTender
Queries:
getTenderById
searchTenders
getActiveTenders
getTenderHistory
Tender State Flow (Sealed Classes):
DRAFT → PUBLISHED → OPEN → CLOSED → EVALUATION → AWARDED → CANCELLED
Business Rules:
Mandatory fields validation
Tender cannot be modified after OPEN
Deadline extension rules
Versioning required

Module 2: Register & Qualify Vendors
Mutations:
registerVendor
updateVendorProfile
submitQualificationDocuments
approveVendor
rejectVendor
Queries:
getVendorById
getQualifiedVendors
getVendorHistory
Business Rules:
KYC verification mandatory
Document validation required
Vendor blacklist handling

Module 3: Submit & Manage Bids
Mutations:
submitBid
updateBid
withdrawBid
encryptBid
resubmitBid
Queries:
getBidById
getBidsByVendor
getBidsByTender
Bid State Flow (Sealed Classes):
CREATED → SUBMITTED → LOCKED → OPENED → EVALUATED → ACCEPTED → REJECTED
Business Rules:
Bid cannot be modified after deadline
Encryption required before submission
Late bids rejected
Multiple bids per vendor rules

Module 4: Evaluate Bids & Score Proposals
Mutations:
evaluateTechnicalBid
evaluateFinancialBid
assignEvaluator
finalizeEvaluation
overrideEvaluation
Queries:
getEvaluationResults
getScoreBreakdown
compareBids
Core Formula:
Final Score = w1⋅Technical Score+w2⋅Financial Score
Business Rules:
Multi-criteria evaluation
Weighted scoring
Independent evaluator inputs
Conflict-of-interest checks

Module 5: Conduct Reverse Auctions
Mutations:
startAuction
placeBidInAuction
updateAuctionRules
closeAuction
Queries:
getAuctionDetails
getAuctionLeaderboard
Business Rules:
Real-time bid updates
Minimum decrement rules
Time extension on last-minute bids


Module 6: Award Contracts & Manage Agreements
Mutations:
awardContract
generateContract
signContract
terminateContract
Queries:
getContractDetails
getAwardHistory
Business Rules:
Award based on evaluation result
Digital signature required
Contract lifecycle tracking

Module 7: Manage Financials & Payments
Mutations:
createPaymentSchedule
releasePayment
processPenalty
refundDeposit
Queries:
getPaymentDetails
getFinancialSummary
Business Rules:
Milestone-based payments
Penalty for delays
Earnest Money Deposit (EMD) handling

Module 8: Ensure Compliance & Audit
Mutations:
logAuditEvent
validateCompliance
flagViolation
Queries:
getAuditLogs
getComplianceReport
Business Rules:
Immutable audit logs
Regulatory compliance checks
Full traceability

Module 9: Notify Stakeholders & Subscriptions
Subscriptions:
tenderPublished
bidSubmitted
evaluationCompleted
contractAwarded
Business Rules:
Real-time notifications
Role-based filtering


Module 10: Detect Fraud & Collusion
Queries:
detectBidCollusion
analyzeVendorPatterns
getFraudAlerts
Business Rules:
Similar bid patterns → flag
Price anomalies detection
Vendor collusion checks

Module 11: Authenticate & Authorize Users
Mutations:
login
refreshToken
logout
Queries:
validateToken
Business Rules:
jwt token validation
Role-based GraphQL access

Module 12: Analyze Tenders & Generate Reports
Queries:
getTenderAnalytics
getVendorPerformance
getProcurementInsights
getSavingsReport
Business Rules:
Aggregation queries (MySQL)
Time-based analytics
Role-based dashboards

GraphQL Schema Example
type Query {
getTenderById(id: ID!): Tender
getBidsByTender(tenderId: ID!): [Bid]
}

type Mutation {
createTender(input: TenderInput): Tender
submitBid(input: BidInput): Bid
}

type Subscription {
tenderPublished: Tender
}

Bonus (Advanced Expectations)
Secure bid encryption mechanism
Real-time auction engine
Conflict-of-interest detection
MySQL partitioning for scalability

Mandatory Testing Requirement
JUnit 5 + Mockito
GraphQL testing
Cover:
Bid evaluation logic
Auction workflows
Fraud detection
Concurrency scenarios
