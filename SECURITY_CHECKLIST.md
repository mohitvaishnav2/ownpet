# ⚠️ SECURITY CHECKLIST FOR GITHUB

## Before Pushing to GitHub:

### ✅ Done:
- [x] Database password removed from DBConnection.java
- [x] Environment variables added (.env.example)
- [x] .env file added to .gitignore
- [x] Sensitive files excluded from git

### 🔒 Manual Steps Required:

1. **Update DBConnection.java:**
   - Open `src/com/petadoption/util/DBConnection.java`
   - Change the default password from "your_password_here" to something generic
   - Or better: Remove the fallback completely

2. **Set Environment Variables (for local development):**
   ```bash
   export DB_URL="jdbc:mysql://localhost:3306/pet_adoption"
   export DB_USER="root"
   export DB_PASSWORD="your_actual_password"
   ```

3. **Create .env file (DO NOT COMMIT THIS):**
   ```bash
   cp .env.example .env
   # Edit .env with your actual credentials
   ```

4. **Double Check .gitignore:**
   - Verify .env is listed
   - Run: `git status` to ensure .env is not tracked

5. **Check for Other Sensitive Data:**
   ```bash
   # Search for passwords
   grep -r "password" --exclude-dir=target --exclude-dir=.git
   
   # Search for API keys
   grep -r "api_key\|apikey\|secret" --exclude-dir=target --exclude-dir=.git
   ```

---

## 📝 README for Users:

Add this to your README.md:

```markdown
## Configuration

1. Copy the environment variables template:
   ```bash
   cp .env.example .env
   ```

2. Edit `.env` with your database credentials:
   ```
   DB_URL=jdbc:mysql://localhost:3306/pet_adoption
   DB_USER=your_username
   DB_PASSWORD=your_password
   ```

3. **Never commit the .env file!**
```

---

## ⚡ Quick Clean Before Push:

```bash
# Check what will be committed
git status

# Make sure these are NOT listed:
# - .env
# - Any files with passwords
# - IDE config files (.idea, .vscode)

# If accidentally added:
git rm --cached .env
git rm --cached -r .idea/
```

---

## 🚨 If You Already Pushed Sensitive Data:

1. **Change all passwords immediately**
2. **Remove from git history:**
   ```bash
   git filter-branch --force --index-filter \
     "git rm --cached --ignore-unmatch .env" \
     --prune-empty --tag-name-filter cat -- --all
   
   git push origin --force --all
   ```

3. **Or use BFG Repo-Cleaner (easier):**
   ```bash
   brew install bfg
   bfg --delete-files .env
   git reflog expire --expire=now --all
   git gc --prune=now --aggressive
   ```

---

**✅ Safe to Push Now!**
