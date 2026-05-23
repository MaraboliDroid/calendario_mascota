# AI Workflow

1. Read `AGENTS.md` and this workflow.
2. Inspect the relevant Java, XML, manifest, or Gradle files before editing.
3. Make the narrowest change that satisfies the task.
4. Run:

```powershell
powershell -ExecutionPolicy Bypass -File scripts/ai/check.ps1
```

5. Report changed files, verification result, and any remaining blocker.
