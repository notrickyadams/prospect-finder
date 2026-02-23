# ProspectFinder

A Java OOP console application that tracks B2B outreach prospects, flags who needs follow-up, and calculates reply and close rates.

---

## What It Does

When you're doing cold outreach to dozens of companies, it's easy to lose track of where every conversation stands. ProspectFinder solves that.

It lets you:
- Store every prospect you've contacted
- Track their stage in the pipeline (email sent, replied, meeting booked, etc.)
- Automatically detect who needs a follow-up (no reply after 3 days)
- Calculate your reply rate and close rate

Think of it as a smart notebook for your outreach — not a CRM, not automation, just clean structured tracking.

---

## The Pipeline

Every prospect moves through stages:

```
LEAD_ADDED → EMAIL_SENT → FOLLOW_UP_1 → FOLLOW_UP_2 → REPLIED → MEETING_BOOKED → CLOSED
                                                                               ↘ NOT_INTERESTED
```

---

## Project Structure

```
ProspectFinder/
│
├── Status.java           # Enum defining all pipeline stages
├── Prospect.java         # Blueprint for a single prospect object
├── ProspectManager.java  # Manages the full list — filtering, analytics
└── Main.java             # Entry point — runs a simulation
```

---

## How to Run

Make sure you have Java installed, then:

```bash
javac *.java
java Main
```

**Expected output:**
```
=== Prospects Needing Follow-Up ===
Nour Tarek | Company: VisionX | Status: EMAIL_SENT

Reply Rate: 60.0%
Close Rate: 20.0%
```

---

## OOP Concepts Used

- **Encapsulation**: private fields with controlled getters/setters
- **Enums**: type-safe pipeline stages, no string typos possible
- **Object modeling**: each prospect is a real object with its own state
- **Collections**: `List<Prospect>` to manage the full pipeline
- **Business logic**: follow-up detection using date comparison

---

This is my first Java OOP project, built to learn object-oriented programming through a real-world scenario. UNTIL NEXT TIME! BYE!
