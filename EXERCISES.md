# Exercises

Seven exercises. The spec below names types, fields, and behaviors you must provide. You still choose internal implementation details unless something is fixed by this text.

Use `Main` to demonstrate unless you use automated tests instead.

Suggested order: 1, 2, 3, 4, 5, 6, 7.

`Page` is not `final`; subclassing is allowed.

---

## Exercise 1 — Specialized page type: `ArticlePage`

Add a class **`ArticlePage`** that **`extends Page`**.

**Required fields (in addition to everything inherited from `Page`):**

| Field | Type | Rules |
|--------|------|--------|
| `author` | `String` | Must not be `null` or blank after trim. |
| `publishedOn` | `java.time.LocalDate` | Must not be `null`. |

**Behavior:** Constructing an `ArticlePage` with invalid `author` or `publishedOn` must fail clearly (`IllegalArgumentException` or similar).

**Demo:** In `Main`, build a tree that includes at least one `ArticlePage` under a normal `Page`, call `addChild` as usual, and show that **`getPath()`** is correct for the article page and its parent. Print or log `author` and `publishedOn` for that page.

**Deliverable:** class exists, validation works, demo shows paths and the two extra fields.

---

## Exercise 2 — Leaf component: `QuoteComponent`

Add a class **`QuoteComponent`** that **`extends Component`** (leaf only: it must not hold a list of child components).

**Required fields:**

| Field | Type | Rules |
|--------|------|--------|
| `attribution` | `String` | Who said it. Must not be `null` or blank after trim. |
| `body` | `String` | The quote text. Must not be `null` or blank after trim. |
| `sourceUrl` | `String` | Optional source link. May be `null` or blank meaning “no link”; if non-blank, must start with `http://` or `https://` or construction fails. |

**Behavior:** Invalid values throw `IllegalArgumentException` (or your documented equivalent) with a short message.

**Demo:** Add a valid `QuoteComponent` to a `Page` in `Main`. Show that one invalid constructor argument is rejected (catch in `Main` or a small test).

**Deliverable:** class exists, all rules enforced, demo + one negative example.

---

## Exercise 4 — `PageLookupService` (recursive)

Create **`org.example.service.PageLookupService`** with:

```text
Optional<Page> findByPath(Page root, String path)
```

**Required behavior:**

- **`root` is null:** return `Optional.empty()` (do not throw).
- **`path` is null, empty, or only whitespace:** return `Optional.empty()` after trim if you use trim for emptiness.
- **Match:** return the **one** page in the subtree rooted at `root` whose **`getPath()`** equals the lookup string you use (use the same string rules as equality elsewhere—typically trim the argument once).
- **No match:** `Optional.empty()`.
- **Implementation:** recursion must be used somewhere in the lookup logic (direct or via a private helper).

**Demo:** Tree with at least three levels (e.g. home → section → detail). Show success for the deepest path and failure for a path that does not exist.

**Deliverable:** class + method + demo (or tests) for success and failure.

---

## Exercise 5 — `SectionOverviewComponent` and recursive **page** subtree count

### `SectionOverviewComponent` (`Component` on a `Page`)

| Field | Type | Rules |
|--------|------|--------|
| `title` | `String` | Must not be `null` or blank after trim (e.g. widget heading: “Section overview”). |

(You may add `Long id` via `Component`.)

**Idea:** On a **section** (or any) page, show **how many pages exist in this branch of the site**: the hosting page **plus every descendant page** reached via `Page#getChildPages()`. That requires walking the tree **downward** — a natural fit for **recursion**.

### `PageSubtreeService` (or equivalent name)

Expose something like:

```text
int countPagesInSubtree(Page root)
```

**Required behavior:** Return **1 +** (for each direct child, **countPagesInSubtree(child)** summed). So the count **includes** `root` and **all** nested pages at any depth.

**Recursion** must be used in the implementation (the service calls itself on each child page).

**Constructor injection:** `SectionOverviewComponent` takes **`PageSubtreeService`** in its constructor and exposes something like **`getPageCountInSection(Page hostingPage)`** that delegates to **`countPagesInSubtree(hostingPage)`**.

**Tests / demo:** Build a small tree (e.g. root with two children, one child has two children) and assert the count matches what you count by hand.

**Deliverable:** `SectionOverviewComponent`, `PageSubtreeService` + impl, tests or demo.

---

## Exercise 6 — `RemotePostPreviewComponent` (HTTP + JSON)

Add a class **`RemotePostPreviewComponent`** that **`extends Component`**.

**Data source:** HTTP **GET** `https://jsonplaceholder.typicode.com/posts/1`  
No API keys. Use a **request timeout** of at most **10 seconds**.

**JSON:** The response matches this shape (field names and types):

```json
{
  "userId": 1,
  "id": 1,
  "title": "string",
  "body": "string"
}
```

**Presentation (what your component must expose or print):** After a successful load, any consumer (e.g. `Main` or `SitePrintService`) must be able to show a **single summary string** or separate getters that together satisfy:

1. Title is prefixed with exactly: `Title: ` then the title text.
2. Body is shown as: first **100 characters** of the body; if longer, append `...` (ellipsis).
3. User id is shown in the form: `userId=<n>` where `n` is the JSON `userId`.

You may store the **raw** JSON fields and compute this presentation in getters, or store the formatted summary—either is fine if the three rules are visible in the demo.

**Errors:** Document in one sentence: behavior when HTTP is not 2xx, timeout, or malformed JSON (e.g. show a fixed error string on the component, or throw—your choice).

**Demo:** `Main` adds this component to a page and, after load, prints or logs the formatted result. Include your documented error behavior if you can simulate failure (optional).

**Deliverable:** class, HTTP + parse, formatted output rules, documented errors.

---

## Exercise 7 — Design pattern

Pick **one** pattern and apply it so the project stays maintainable as component types grow:

- **Visitor** for printing (replace the large `switch` in `SitePrintService` with `accept(visitor)` on components), **or**
- **Factory** for creating exercises’ components with consistent ids, **or**
- **Strategy** for formatting `RemotePostPreviewComponent` output.

**Required:**

- A short **comment** in code or a **`README.md`** paragraph naming the pattern and **where** it lives.
- **Every** `Component` subtype you introduced in exercises 2–6 (`QuoteComponent`, `TabsContainer`, `SectionOverviewComponent`, `RemotePostPreviewComponent`) must participate in the pattern where relevant (e.g. all have `accept` if Visitor; factory methods for each if Factory).

**Deliverable:** pattern documented; reviewer can add another leaf component without editing the same central `switch` **if** you chose Visitor (or equivalent benefit for Factory/Strategy).

---

## For mentors (rubric)

| Ex | Check |
|----|--------|
| 1 | `ArticlePage` fields and validation; paths in tree. |
| 2 | `QuoteComponent` three fields; URL rule; negative test. |
| 3 | `TabsContainer` 1–6 panels; null reject; recursion in walk/print. |
| 4 | Recursive lookup; null root/path handling. |
| 5 | `SectionOverviewComponent`; `PageSubtreeService` recursive `countPagesInSubtree`; constructor injection; demo or tests. |
| 6 | GET + parse + three formatting rules + timeout + documented errors. |
| 7 | Pattern named; all new components integrated; extension story improved. |
