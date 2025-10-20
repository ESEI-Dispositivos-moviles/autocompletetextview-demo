# AutoCompleteTextViewDemo

Android sample project that showcases how to build an `AutoCompleteTextView` backed by a static list of cities. The UI consists of a single activity that hosts `CityPickerFragment`, which wires the dropdown to the `R.array.cities` resource, shows the suggestions as soon as the field gains focus, and reflects the selection in a text label.

## Branches

- `main` – Complete walkthrough version with every TODO solved. Use this branch to review the final code for the fragment, adapter wiring, and focus handling.
- `starter-code` – Starting point for hands-on practice. The UI layout and resources are in place, but the fragment leaves the key TODOs empty so you can implement the adapter setup and interaction logic yourself.

## Getting Started

1. Open the project in Android Studio (Giraffe or newer recommended).
2. Let Gradle sync the dependencies.
3. Choose a device or emulator running API level 24 or higher.
4. Press **Run** to launch the demo.

Once the app starts, tap the input field to see the list of available cities and pick one to update the on-screen label.

## Project Notes

- Key logic lives in `app/src/main/java/gal/uvigo/autocompletetextviewdemo/CityPickerFragment.kt`.
- City names are defined in `app/src/main/res/values/arrays.xml`.
- Layouts can be found in `app/src/main/res/layout/`, with the fragment inflated by `MainActivity`.
