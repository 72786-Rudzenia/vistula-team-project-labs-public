# Assessment design (transparent to students)

Each PR is a separate submission. The branch/PR author identifies the public GitHub account; actual university ID mapping and grades are private. There is no need to merge student solutions, use reflection, or create one class per student. Each checkout has the same contracts, source paths and tests; the instructor runs identical tests for each submission. This also avoids merge conflicts between students who modify the same starter files.

## Instructor workflow
1. Enumerate PRs (open and closed, as appropriate) using GitHub API or `gh pr list --state all --limit 500 --json number,author,headRefName,headRefOid,createdAt,updatedAt,url`. Record the exact head commit SHA and submission cutoff. Check the branch name and compare against private roster.
2. Obtain each PR snapshot, for example fetch `refs/pull/NUMBER/head` from the upstream repository, verify its SHA, and check out the SHA in an isolated disposable environment. A branch name alone is not sufficient because the branch can change.
3. Verify diffs against the instructor starter: inspect changes to tests, POM, scripts and CI; restore trusted tests/configuration for grading. Do not run student-modified build scripts on a trusted host.
4. Use a fresh sandbox per submission, no credentials or write permissions, no host mounts, bounded CPU/memory/time and restricted network. Pre-cache Maven dependencies. Never execute student code in a privileged pull_request_target workflow. Treat all generated files as untrusted.
5. Run the same Maven commands from the respective project directories:
   - `mvn -B -fae test` — baseline compilation/smoke tests
   - `mvn -B -P exercises -DstudentId=LOGIN -fae test` — Java fundamentals
   - `mvn -B -P exercises -DstudentId=LOGIN test` — book API.
6. Collect module-level Surefire XML reports from target/surefire-reports. Count passed/failed/skipped tests by exercise and record build failures separately. A failed task is expected for unfinished work; a compiler error is a different result. Check UI task manually, and inspect commit scope/PR. Exercise tests are not proof of authorship. Confirm understanding in individual practical assessment.
7. Save private CSV/summary with PR number, public login, private roster mapping, commit SHA, task results and verification notes. Do not commit individual grades or personal information to this public repository.

## Future automation
An assessment agent can iterate over PR SHAs, run the same trusted test suite, aggregate reports and write a summary in the instructor's private repository. No per-student test code is needed. The current repository provides the reusable tests and an XML summarizer; orchestration and sandbox provisioning remain instructor responsibilities.
