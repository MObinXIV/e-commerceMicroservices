Set-Location "d:\Software\ecommerceMicroservice"
git add -A
git commit -m "chore: remove temp files"
git push origin main --force 2>&1 | Out-File "d:\Software\ecommerceMicroservice\push-result.log"
