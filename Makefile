.PHONY: help \
	runAndroid \
	runDesktop \
	runHot \

help:
	@echo "help         Show this help"
	@echo "runAndroid   Run app on Android"
	@echo "runDesktop   Run app on Desktop"
	@echo "runHot       Run app on Desktop (hot)"

runAndroid:
	./gradlew :composeApp:assembleDebug

runDesktop:
	./gradlew :composeApp:run

runHot:
	./gradlew :composeApp:hotRunJvm
