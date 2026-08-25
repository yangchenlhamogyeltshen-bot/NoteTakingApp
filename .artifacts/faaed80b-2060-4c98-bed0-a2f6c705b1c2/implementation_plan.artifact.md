# Implementation Plan - Lab Work #03 Note Taking App

Implement a simple note-taking application using Kotlin, XML, Fragments, and Navigation component.

## User Review Required

> [!IMPORTANT]
> The implementation uses an in-memory repository as requested. Data will be lost when the app process is killed.
> We will use `Bundle` for navigation instead of `Safe Args` to keep the configuration simple and avoid plugin issues.

## Proposed Changes

### Build Configuration

#### [MODIFY] [libs.versions.toml](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/gradle/libs.versions.toml)
Add versions and library definitions for Navigation, Fragment, and RecyclerView.

#### [MODIFY] [build.gradle.kts](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/app/build.gradle.kts)
Enable View Binding and add the new dependencies.

---

### Data Layer

#### [NEW] [Note.kt](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/app/src/main/java/com/example/notetakingapp/Note.kt)
Simple data class for notes.

#### [NEW] [NoteRepository.kt](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/app/src/main/java/com/example/notetakingapp/NoteRepository.kt)
In-memory storage for notes.

---

### UI - Layouts

#### [MODIFY] [activity_main.xml](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/app/src/main/res/layout/activity_main.xml)
Container for fragments.

#### [NEW] [fragment_note_list.xml](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/app/src/main/res/layout/fragment_note_list.xml)
List screen with FAB.

#### [NEW] [fragment_add_edit_note.xml](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/app/src/main/res/layout/fragment_add_edit_note.xml)
Editor screen.

#### [NEW] [item_note.xml](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/app/src/main/res/layout/item_note.xml)
Individual list item.

#### [NEW] [nav_graph.xml](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/app/src/main/res/navigation/nav_graph.xml)
Navigation definition.

#### [MODIFY] [strings.xml](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/app/src/main/res/values/strings.xml)
Required string resources.

---

### UI - Logic

#### [MODIFY] [MainActivity.kt](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/app/src/main/java/com/example/notetakingapp/MainActivity.kt)
Basic activity setup.

#### [NEW] [NoteAdapter.kt](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/app/src/main/java/com/example/notetakingapp/NoteAdapter.kt)
RecyclerView adapter.

#### [NEW] [NoteListFragment.kt](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/app/src/main/java/com/example/notetakingapp/NoteListFragment.kt)
Fragment for displaying the list.

#### [NEW] [AddEditNoteFragment.kt](file:///C:/Users/Yangchen/AndroidStudioProjects/Notetakingapp/app/src/main/java/com/example/notetakingapp/AddEditNoteFragment.kt)
Fragment for adding/editing notes.

## Verification Plan

### Automated Tests
- Build the project to ensure all dependencies and bindings are correctly configured.

### Manual Verification
- Launch the app and verify:
    - Empty state message is shown initially.
    - Adding a note updates the list.
    - Clicking a note opens the editor with pre-filled data.
    - Editing a note updates the list.
    - Clicking the delete button shows a confirmation dialog and removes the note if confirmed.
    - Input validation works (title and content required).
