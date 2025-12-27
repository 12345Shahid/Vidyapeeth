#!/bin/bash

# Vidyapeeth Verification Script 🚀

echo "--- Adding Guru (Teacher) ---"
curl -X POST http://localhost:8080/api/dak/guru \
-H "Content-Type: application/json" \
-d '{"nam_bolobolo": "Guru Ji", "bisoy_expert": "Magic"}'
echo -e "\n"

echo "--- Adding Shishya (Student) ---"
curl -X POST http://localhost:8080/api/dak/student \
-H "Content-Type: application/json" \
-d '{"dak_nam": "Choton", "email_asli": "choton@magic.com"}'
echo -e "\n"

echo "--- Adding Pathshala (Course) ---"
curl -X POST http://localhost:8080/api/dak/course \
-H "Content-Type: application/json" \
-d '{"shironam_ajob": "Ajob Magic 101", "bivoron_lomba": "Bujhle bujhoto, nahile na!", "ustadji": {"id_asol": 1}}'
echo -e "\n"

echo "--- Enrolling (Milap) ---"
curl -X POST http://localhost:8080/api/dak/enroll/1/1
echo -e "\n"

echo "--- Getting All Enrollments ---"
curl -X GET http://localhost:8080/api/dak/all
echo -e "\n"
