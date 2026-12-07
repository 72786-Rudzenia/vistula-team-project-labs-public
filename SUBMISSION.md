# Laboratory workflow

## 1. Prepare your environment
Environment setup is an engineering skill and part of the exercise. Check:
```sh
git --version
java -version
mvn -version
```
Use JDK 17+ (not just JRE), Maven 3.9+, Git. Use a terminal or Git Bash.
- Git for Windows / PortableGit: https://git-scm.com/download/win
- Temurin JDK (ZIP option): https://adoptium.net/
- Maven binary ZIP: https://maven.apache.org/download.cgi
- IntelliJ IDEA, Eclipse IDE, VS Code with Java extension pack, or a text editor and terminal.
- You may extract ZIP distributions in your own writable folder, set JAVA_HOME and add the JDK and Maven bin directories to PATH for the current terminal. Do not bypass university security controls.
- If an installation is blocked, try available portable tools or another permitted workstation; ask the instructor for help. Do not spend the whole session troubleshooting alone.

## 2. Fork and create your individual branch
This public repository is read-only for most students. Fork it using GitHub, then clone YOUR fork:
```sh
git clone https://github.com/YOUR-LOGIN/vistula-team-project-labs-public.git
cd vistula-team-project-labs-public
git switch -c student/YOUR-LOGIN
```
Replace YOUR-LOGIN with your GitHub login, e.g. student/alex-dev. Use the same login for the public studentId fields in the tasks. Do not publish your real university ID, personal email or real names. Submit your PR URL and actual university ID privately through Platon or the designated university channel.
If you already created your branch, use git switch student/YOUR-LOGIN. Do not create a new branch for every task.

## 3. Work and commit
- Read each task's instructions. Work in the specified project. Do not change the supplied tests, contracts, build configuration or another student's work to make results pass.
- Each commit should cover ONE task only; multiple commits for the same task are fine. In the shared REST project, stage only the changes belonging to your current task. Do not include generated target directories or IDE settings.
- Use descriptive messages, e.g. `java task-01: implement student card`.
- Run the build before pushing. Incomplete exercise tests are expected; compilation errors and regressions are not. Fix a broken build before submission. Build-breaking changes or direct changes to main may affect the workflow component of your assessment only under the published course criteria; do not hide errors or disable tests.
- NEVER push directly to main (including your fork). Work only on your student branch.
```sh
git status
git add java/fundamentals/task-01-student
git commit -m "java task-01: implement student card"
git push -u origin student/YOUR-LOGIN
```
For later commits use git push. Use git add -p if several tasks touch the same file.

## 4. Submit one pull request
Open a GitHub pull request from your fork's student/YOUR-LOGIN branch to the instructor repository's main. Title: `[LAB] YOUR-LOGIN - Java exercises`. List completed tasks, commands run, known incomplete tasks and any assistance used. One PR per student for this exercise set. Further pushes update that PR. A PR is your submission; it is not necessary to merge it. Do not close or merge it yourself. Submit the link privately as instructed in class.

You may discuss approaches and review a partner's code, but each student writes, commits and explains their own solution. Follow the instructor's AI rules. Be prepared to reproduce a similar solution individually.

## 5. Environment issues
Ask the instructor in the lab or on Teams. If a reproducible environment issue persists, create an issue using the Environment problem template. Include exact command, error, attempted fixes and group/workstation if appropriate. Redact personal information, paths containing names, tokens and credentials from screenshots. Provide your actual student ID only privately. Multiple distinct issues are fine. A report is a request for help, not an automatic waiver.
