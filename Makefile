.PHONY: help \
	runAndroid \
	runDesktop \

help:
	@echo "help         Show this help"
	@echo "runAndroid   Run app on Android"
	@echo "runDesktop   Run app on Desktop"

runAndroid:
	./gradlew :composeApp:assembleDebug

runDesktop:
	./gradlew :composeApp:run
