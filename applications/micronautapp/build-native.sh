./mvnw clean package -DskipTests 2>&1 | tee build.log
cp -r target target_jvm
mv build.log target_jvm

./mvnw clean package -Dpackaging=native-image -DskipTests -DskipNativeTests -DbuildArgs="-H:BuildOutputJSONFile=build.json,--emit build-report,-J-Xmx40G" 2>&1 | tee build.log
cp -r target target_native_default
mv build.json target_native_default
mv build.log target_native_default

./mvnw clean package -Dpackaging=native-image -DskipTests -DskipNativeTests -DbuildArgs="-Os,-H:BuildOutputJSONFile=build.json,--emit build-report,-J-Xmx40G" 2>&1 | tee build.log
cp -r target target_native_Os
mv build.json target_native_Os
mv build.log target_native_Os

./mvnw clean package -Dpackaging=native-image -DskipTests -DskipNativeTests -DbuildArgs="-O3,-H:BuildOutputJSONFile=build.json,--emit build-report,-J-Xmx40G" 2>&1 | tee build.log
cp -r target target_native_O3
mv build.json target_native_O3
mv build.log target_native_O3

./mvnw clean package -Dpackaging=native-image -DskipTests -DskipNativeTests -DbuildArgs="--gc=G1,-H:BuildOutputJSONFile=build.json,--emit build-report,-J-Xmx40G" 2>&1 | tee build.log
cp -r target target_native_G1
mv build.json target_native_G1
mv build.log target_native_G1

./mvnw clean package -Dpackaging=native-image -DskipTests -DskipNativeTests -DbuildArgs="--gc=epsilon,-H:BuildOutputJSONFile=build.json,--emit build-report,-J-Xmx40G" 2>&1 | tee build.log
cp -r target target_native_epsilon
mv build.json target_native_epsilon
mv build.log target_native_epsilon

./mvnw clean package -Dpackaging=native-image -DskipTests -DskipNativeTests -DbuildArgs="--pgo-instrument,-H:BuildOutputJSONFile=build.json,--emit build-report,-J-Xmx40G" 2>&1 | tee build.log
cp -r target target_native_pgo_instrument
mv build.json target_native_pgo_instrument
mv build.log target_native_pgo_instrument

./mvnw clean package -Dpackaging=native-image -DskipTests -DskipNativeTests -DbuildArgs="-march=native,-H:BuildOutputJSONFile=build.json,--emit build-report,-J-Xmx40G" 2>&1 | tee build.log
cp -r target target_native_march_native
mv build.json target_native_march_native
mv build.log target_native_march_native

./mvnw clean package -Dpackaging=native-image -DskipTests -DskipNativeTests -DbuildArgs="-march=compatibility,-H:BuildOutputJSONFile=build.json,--emit build-report,-J-Xmx40G" 2>&1 | tee build.log
cp -r target target_native_march_compatibility
mv build.json target_native_march_compatibility
mv build.log target_native_march_compatibility

./mvnw clean package -Dmicronaut.aot.enabled=true -DskipTests 2>&1 | tee build.log
cp -r target target_jvm_aot
mv build.log target_jvm_aot

./mvnw clean package -Dpackaging=native-image -DskipTests -DskipNativeTests -Dmicronaut.aot.enabled=true -DbuildArgs="-H:BuildOutputJSONFile=build.json,--emit build-report,-J-Xmx40G" 2>&1 | tee build.log
cp -r target target_native_default_aot
mv build.json target_native_default_aot
mv build.log target_native_default_aot

# cp -a default.iprof /home/brooklyn/
#./mvnw clean package -Dpackaging=native-image -DskipTests -DskipNativeTests -DbuildArgs="--pgo=/home/brooklyn/default.iprof,-H:BuildOutputJSONFile=build.json,--emit build-report,-J-Xmx40G" 2>&1 | tee build.log
#cp -r target target_native_pgo
#mv build.json target_native_pgo
#mv build.log target_native_pgo