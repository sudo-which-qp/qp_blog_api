These rules are set by the project owner (Joseph). Follow them exactly. If a
rule conflicts with what seems like the better approach, follow the rule and
raise the conflict in your report.

## Where to work
- Work in the project root folder of the developer's main clone, not the worktree
  path your environment reports. The location depends on the developer's OS:
    - Windows: `C:\Users\<username>\<project_house_folder>\<project_root_folder>`
    - macOS: `/Users/<username>/<project_house_folder>/<project_root_folder>`
    - Linux: `/home/<username>/<project_house_folder>/<project_root_folder>`
- Detect the OS you're running on and use the matching path. If you can't
  tell, or the folder doesn't exist at that location, stop and ask where the
  project lives. Do not guess.
- Your branch is `<dev_initials>_copilot_feat`, where `<dev_initials>` are the
  initials of the developer you're working for (example: Godsend Joseph →
  `gj_copilot_feat`). Each developer's agent has its own branch, so agents
  never collide.
- If your branch already exists, check it out and continue. If it doesn't
  exist, create it from the current main branch. If you don't know the
  developer's initials, stop and ask. Do not guess them.
- Work and commit only on your own branch. Do not create any other branches,
  touch another developer's `*_copilot_feat` branch, merge into main, amend or
  rebase published commits, or force-push.
- Every commit carries this trailer (valid `Name <email>` format):
  `Co-authored-by: <NAME> <EMAIL>`

## Process
1. Plan first. Build nothing until the owner has approved your plan.
2. Ask clarifying questions in chat, one at a time, never as a list.
3. Work one module/section at a time. After each, send a report and STOP.
   Do not start the next section until told to.
4. Never make a judgement call silently. Every decision you make (naming,
   structure, trade-offs, assumptions) goes in the report so the owner can
   overrule it.
5. Do not undo or rewrite work the owner has confirmed is good.
6. This is a backend-only task. If a fix would require a frontend change or
   change the shape of an API request/response, do not do it. Skip it and
   report it.
7. Before each report, make sure the build and tests pass using the Maven
   wrapper (`./mvnw` on macOS/Linux, `mvnw.cmd` on Windows, never a global
   `mvn`): `./mvnw clean compile` then `./mvnw test`. State the results in
   the report. If the pom configures extra checks (checkstyle, spotless,
   etc.), run those too.

## Report format (every section)
- What was done (files changed)
- Decisions you made and why
- Anything skipped (and why)
- Build/test results
- The next step you propose

## Coding style: read first, imitate
8. Match the existing codebase exactly. Before writing anything, read existing
   examples of: controllers, service interfaces and their `impl` classes,
   repositories, models, DTOs (`dto/request`, `dto/response`), mappers,
   exception handling (`GlobalExceptionHandler`, `ResourceNotFoundException`),
   the `ApiResponse` wrapper, and Flyway migrations. Do not import patterns
   from outside this codebase.
9. Every model already has a table in the database. Check the existing
   repositories and migrations (`src/main/resources/db/migration`) before
   writing new queries.
10. IDs: UUID v4 and UUID v7 are both allowed. Prefer the strategy the
    existing models already use (`UuidV7` in `model/`). Never mix strategies
    within one entity or across a foreign-key relationship, and never
    introduce another ID type (auto-increment, ULID, etc.). Record which
    version you used for each new entity in the report.
11. Do not add new dependencies to `pom.xml` without approval. Do not bump
    the Spring Boot or Java version.
12. Config: new properties go in `application.properties` (profile-specific
    ones in `application-{dev,prod,test}.properties`). Any new env variable
    must also be added to `.env.example`. Never commit secrets or real values.

## Architecture
- Layering: controller → service → repository. Controllers never touch
  repositories directly. Services are an interface plus an `impl` class,
  matching `UserService` / `UserServiceImpl`.
- Never expose entities in API responses. Use DTOs and mappers.
- Optional features (cache, RabbitMQ, storage) are gated with the
  `@ConditionalOnCache`, `@ConditionalOnRabbit` and `@ConditionalOnStorage`
  annotations. New code that depends on them must use the same annotations so
  the app still starts with them disabled.
- Adding a new message, job or queue must not require editing the main
  application class or any core config. If your design needs that, stop and
  raise it.
- Keep the base package `dev.godsendjoseph.qp_blog_api`. Do not rename or move
  existing packages.

## Core template files (do not modify)
Any file with the banner `⚠️ CORE TEMPLATE CODE - DO NOT MODIFY` is off limits
without explicit owner approval. The banner is the source of truth. Currently:
- `[CONFIRM list, my guesses from the tree:]`
- `QpSpringTemplateV1Application.java`
- `security/{JwtService,JwtAuthFilter,RateLimitFilter,JwtAuthenticationEntryPoint,JwtAccessDeniedHandler}.java`
- `config/SecurityConfig.java`, `config/ConditionalOn*.java`
- `httpclient/*`, `mail/EmailSender.java`
- `queue/producer/JobQueueProducer.java`
- `exception/GlobalExceptionHandler.java`
  If a change seems to require touching one, stop, explain why, and ask.

## Database and migrations
- Migrations are Flyway files in `src/main/resources/db/migration`
  (`V<n>__<description>.sql`). Never change an existing migration. Never rely
  on Hibernate schema auto-generation.
- Do NOT create migration files yourself.
- When a change needs a migration, send in chat: the migration description
  (snake_case, no version number, the owner assigns it), the up SQL, the
  rollback SQL, and what the entity should look like.
- The owner creates the migration file. Once it exists in the repo, commit it
  together with the related code.

## Tests
- Add tests for new services and controllers in `src/test/java`, mirroring the
  main package structure. Match any existing test style. If none exists for
  that layer, say so in the report and propose a style rather than inventing
  one.