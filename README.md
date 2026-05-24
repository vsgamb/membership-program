# Membership-Program

Tiered membership backend for FirstClub — subscription plans, tier benefits, and eligibility based on user activity.

Java 17, Dropwizard. In-memory storage. Entry point: `MembershipApplication` (registers REST resources below).

## Resources

| Resource | Path | Use |
|----------|------|-----|
| `MembershipPlanResource` | GET `/plans` | List available plans |
| `MembershipTierResource` | GET `/tiers` | List tiers and benefits |
| `SubscriptionResource` | POST `/subscriptions` | Subscribe (plan + tier) |
| | GET `/subscriptions/{userId}` | Current membership |
| | PUT `/subscriptions/{userId}/upgrade` | Upgrade tier |
| | PUT `/subscriptions/{userId}/downgrade` | Downgrade tier |
| | DELETE `/subscriptions/{userId}` | Cancel |
| `UserActivityResource` | POST `/users/{userId}/orders` | Record order activity |
| | PUT `/users/{userId}/cohort` | Set user cohort |
| | GET `/users/{userId}/tier-evaluation` | Preview eligible tier |

Package: `com.firstclub.membership.resources`

## Config (`config.yml`)

Plans, tiers, and perks come from `membershipCatalog`. Editable without code changes:

- Plans (type, price, name)
- Tiers, default tier, benefits
- Eligibility (min orders, min monthly spend, cohorts)

Restart after changes.

## Run

Requires Java 17+ and Maven.

```bash
cd membership-program
mvn clean package -Dmaven.test.skip=true
java -jar target/membership-program-1.0.0-SNAPSHOT.jar server config.yml
```

http://localhost:8080
