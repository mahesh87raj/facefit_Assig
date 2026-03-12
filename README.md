FaceFit AR – Android Application Documentation

1. Introduction
FaceFit AR is an Android application that applies fun filters on a user’s face in real time. The app
uses the phone camera to detect a face and then places filters like glasses, crowns, animal ears,
and masks on the face. The main goal of this application is to make face filters work smoothly and
correctly without delay.

2. Objective
• Build a real■time face filter Android application.
• Detect facial landmarks such as eyes, nose, and mouth.
• Place filters correctly on the detected face.
• Allow users to capture photos with filters.
• Provide a smooth and simple user experience.

3. Technologies Used
• Kotlin – programming language used to build the Android app.
• CameraX – used to access the mobile camera.
• Google ML Kit – used for face detection and landmark tracking.
• Firebase Authentication – used for login and signup.
• Firebase Firestore – used to store user data.
• Git and GitHub – used for version control and project management.

4. Application Architecture
The project follows MVVM architecture. In this structure, the Model handles data, the View handles
the user interface, and the ViewModel connects the UI with the data. This makes the project
organized and easy to maintain.

5. Core Features
• User Authentication – Users can create an account and log in using email and password.
• Real■Time Face Detection – The app detects faces using ML Kit.
• Face Filters – Filters such as glasses, crowns, and animal ears are placed on the face.
• Media Capture – Users can capture photos with the filter applied and save them to the gallery.

6. UI / UX Design
• Full■screen camera preview for better experience.
• Filter selection at the bottom of the screen.
• Simple and clean interface.
• Responsive layout for different screen sizes.
7. Performance Optimization
• Use GPU rendering for smooth filter display.
• Manage bitmap memory carefully.
• Reduce lag during camera preview.
• Ensure fast camera startup.

8. User Flow
• User opens the application.
• User logs in or signs up.
• Camera screen opens.
• User selects a filter.
• Filter appears on the face.
• User captures a photo and saves it to the gallery.
9. Conclusion
FaceFit AR demonstrates Android development, AI integration, and good UI design. The application
provides real■time face filters with smooth performance. It also shows how modern tools like
CameraX, ML Kit, and Firebase can be used to build a smart and interactive mobile application.
