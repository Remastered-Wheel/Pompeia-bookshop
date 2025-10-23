.PHONY: help \
	update \
	runAndroid \
	runDesktop \
	runHot \

help:
	@echo "help         Show this help"
	@echo "update       Show which dependencies can update"
	@echo "runAndroid   Run app on Android"
	@echo "runDesktop   Run app on Desktop"
	@echo "runHot       Run app on Desktop (hot)"

update:
	./gradlew dependencyUpdates

runAndroid:
	./gradlew :composeApp:assembleDebug

runDesktop:
	./gradlew :composeApp:run

runHot:
	./gradlew :composeApp:hotRunJvm
