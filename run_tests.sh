#!/bin/bash




BROWSER=${1:-chrome}
REMOTE=${2:-false}
REMOTE_URL=${3:-http://localhost:4444/wd/hub}


echo "Запуск тестов Wishlist"
echo "Браузер: $BROWSER"
echo "Удаленный запуск: $REMOTE"
echo "Remote URL: $REMOTE_URL"
echo "---------------------------"


./gradlew clean test \
    -Dbrowser="$BROWSER" \
    -Dremote="$REMOTE" \
    -Dremote.url="$REMOTE_URL" \
    -Dmaven.test.failure.ignore=false \
    | tee test_results.log


if [ $? -eq 0 ]; then
    echo "Тесты завершились успешно "
else
    echo "Тесты завершились с ошибками "
fi
