# TestPilot AI — Product Backlog

Version 0.1 | Proposed baseline | 24 November 2026

This backlog records possible future work. It is not a delivery promise. The February MVP Must requirements and release gates in [PRODUCT.md](PRODUCT.md) take precedence. None of the deferred features is implemented or scheduled. Revisit after the core is stable and only promote items with evidence of value and available capacity.

## 1. Approved optional requirements

These retain their previously approved MoSCoW priorities; the final scope proposal schedules none by default.

| Backlog ID | Requirement | Priority | Dependency / entry condition | Expected benefit |
|---|---|---|---|---|
| BL-001 | FR-INV-006: group identical error signatures | Should | Reliable report parser and evidence normalisation | Avoid repeated investigation |
| BL-002 | FR-DSH-008: test-name search | Should | Working execution dashboard | Locate failures quickly |
| BL-003 | FR-INV-007: recurring failures across runs | Could | Stable cross-run test identity and multiple executions | Distinguish new and repeated failures |
| BL-004 | FR-AI-015: retrieve similar verified historical failures | Could | Sufficient verified reviews, stable baseline, retrieval evaluation | Improve context for ambiguous failures |
| BL-005 | FR-DSH-009: trend charts | Could | Reliable execution history | Identify patterns over time |
| BL-006 | FR-REV-006: file export | Could | Stable copyable summary format | Easier sharing outside platform |

## 2. Post-MVP candidates

Priority tiers indicate provisional investigation order, not deadlines. P1 = first candidates to validate; P2 = later candidates requiring more evidence; P3 = conditional commercial/scale work. Effort is relative and provisional (S/M/L/XL); not a time estimate.

| ID | Candidate | Tier | Effort | Entry condition / rationale |
|---|---|---|---|---|
| BL-007 | GitHub Actions report import / GitHub integration | P1 | L | Manual upload validated; users identify import friction; design least-privilege access and artifact retention handling. |
| BL-008 | Jira/GitHub Issues integration (FR-REV-007) | P1 | M | Copyable reports proven useful; users request direct issue creation; require human approval and deduplication. |
| BL-009 | Playwright trace/screenshot ingestion | P1 | L | Demonstrate that JSON-only evidence is insufficient; define safe size/type limits and sensitive-data policy. |
| BL-010 | Historical failure search using SQL | P1 | M | BL-004 prerequisite: enough verified history and measurable retrieval benefit. |
| BL-011 | Embeddings, RAG and hybrid retrieval | P2 | L | Compare against SQL and no-retrieval baselines; require evidence of improved grounded analysis and acceptable cost. |
| BL-012 | Advanced cross-run flakiness detection | P2 | L | Reliable cross-run identities, sufficient history and validated detection methodology. |
| BL-013 | Support Selenium, JUnit XML or other formats | P2 | L | Playwright parser stable and customer demand verified; introduce one format at a time. |
| BL-014 | Source-aware fix suggestions and locator repair | P2 | L | Validated classification; authorised source context; sandboxed test validation and human review. |
| BL-015 | Automatically generate proposed fix pull requests | P2 | XL | BL-014 works reliably; least privilege, isolated execution, audit and approval; never auto-merge by default. |
| BL-016 | Generate new test cases | P2 | L | Separate validated user need; clear acceptance and evaluation strategy. |
| BL-017 | Tool calling and autonomous agent experiments | P2 | L/XL | A specific workflow requires tools; demonstrate value over simpler approaches; define restricted permissions and human approval. |
| BL-018 | Multi-organisation tenancy and RBAC (FR-ACC-006) | P3 | XL | Validated multi-customer demand; design data isolation, authorisation, migration and tenant-specific quotas. |
| BL-019 | Enterprise SSO (FR-ACC-007) | P3 | L | Enterprise customer requirements validated. |
| BL-020 | Subscription billing and public signup | P3 | XL | Demand and cost model validated; tenant isolation and security in place; assess obligations. |
| BL-021 | Enterprise compliance/security features | P3 | XL | Actual customer/security requirements; jurisdiction and contractual review. |
| BL-022 | Advanced distributed infrastructure (Kafka/Kubernetes, autoscaling, multi-region) | P3 | XL | Measured bottleneck or availability need justifies added operational complexity. |
| BL-023 | Full distributed tracing platform | P3 | M/L | Correlation IDs and existing metrics prove insufficient for real operational needs. |
| BL-024 | Commercial branding and naming clearance | P3 | M | Before commercial launch, investigate naming conflicts, trademarks and domain availability; working name only. |

Note: BL-004 describes the user-facing retrieval capability, BL-010 a candidate SQL implementation, and BL-011 an alternative/extension. They are not three independent commitments.

## 3. Product discovery track

Start interviews early when possible without displacing core development. Suggested research tasks: identify five potential users, understand existing failure triage workflows and competing tools, run at least three guided demos when a usable prototype exists, measure comparable investigation times, and explore adoption and willingness to pay. Record anonymised findings and limitations. These are discovery objectives, not proof of demand or technical release blockers.

## 4. Backlog intake template

Use this structure for every proposed new item:

- ID / title:
- User story (As a ..., I want ..., so that ...):
- Evidence of need / problem:
- Expected benefit and success measure:
- Dependencies and risks:
- Relative effort and ongoing cost:
- Priority / proposed release:
- Acceptance criteria:
- Decision and reason / what would be displaced:
- Status (Proposed, Ready, In progress, Verified, Deferred, Rejected):

## 5. Prioritisation and change control

1. Check whether a proposal is necessary for an approved Must requirement or release gate.
2. If it is a defect or safety issue in the existing scope, track it as current work rather than a speculative feature.
3. Otherwise document user evidence, value, effort, risk, and dependencies before prioritising.
4. Do not promote work simply because a technology is attractive for a CV. Compare simpler alternatives first.
5. Admit a new pre-release item only through an explicit scope review: update PRD, acceptance criteria and schedule; identify displaced optional work or revisit the deadline.
6. Review backlog at milestone boundaries, not every time a new idea arises.
