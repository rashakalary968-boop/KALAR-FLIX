#!/data/data/com.termux/files/usr/bin/bash
read -r -p "Paste Token: " T
git remote set-url origin "https://rashakalary968-boop:${T}@github.com/rashakalary968-boop/kalar_film_android-app.git"
git push -u origin main --force
git remote set-url origin "https://github.com/rashakalary968-boop/kalar_film_android-app.git"
