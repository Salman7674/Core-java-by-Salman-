#!/bin/bash

echo "Starting auto-sync for GitHub... Press Ctrl+C to stop."
echo "I will check for changes every 2 minutes and push them automatically."

while true; do
    # Check if there are any changes (modified, added, or deleted files)
    if [[ $(git status --porcelain) ]]; then
        echo "Changes detected at $(date). Committing and pushing..."
        git add .
        git commit -m "Auto-update: $(date)"
        git push origin main
        echo "Push successful!"
    fi
    # Wait for 120 seconds (2 minutes) before checking again
    sleep 120
done
