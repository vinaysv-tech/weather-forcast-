# Navigation Bar Implementation

## Overview

This document explains the implementation of the navigation bar for the Weather Forecast Application. The navigation bar provides consistent navigation across all pages and includes responsive design for mobile devices.

## Features

1. **Responsive Design**: Adapts to different screen sizes
2. **Active Page Highlighting**: Current page is highlighted in the navigation
3. **Sticky Header**: Navigation remains visible when scrolling
4. **Mobile-Friendly**: Collapses into a mobile menu on smaller screens
5. **Consistent Branding**: Includes a brand logo/link on all pages

## Implementation Details

### CSS Styles

The navigation bar styles are defined in [styles.css](frontend/css/styles.css):

- `.navbar`: Main navigation container with flexbox layout
- `.navbar-brand`: Brand/logo styling
- `.navbar-nav`: Navigation links container
- `.navbar-nav li a.active`: Active page highlighting
- Media queries for responsive design on screens smaller than 768px

### HTML Structure

Each page includes the following navigation structure:

```html
<nav class="navbar">
    <a href="index.html" class="navbar-brand">WeatherApp</a>
    <ul class="navbar-nav">
        <li><a href="index.html" class="active">Home</a></li>
        <li><a href="login.html">Login</a></li>
        <li><a href="signup.html">Sign Up</a></li>
    </ul>
</nav>
```

### JavaScript Functionality

The [navbar.js](frontend/js/navbar.js) file provides:

1. **Active Page Detection**: Automatically adds the "active" class to the current page link
2. **Mobile Menu Toggle**: Handles mobile menu expansion/collapse (future enhancement)

## Pages Updated

1. [index.html](frontend/index.html) - Home page
2. [login.html](frontend/login.html) - User login page
3. [signup.html](frontend/signup.html) - User registration page
4. [landing.html](frontend/landing.html) - Weather dashboard page

## Responsive Design

The navigation bar adapts to different screen sizes:

- **Desktop (>768px)**: Horizontal layout with brand on left and links on right
- **Mobile (≤768px)**: Vertical stacked layout with centered elements

## Future Enhancements

1. Add mobile menu toggle functionality for better mobile experience
2. Implement user-specific navigation (e.g., logout link when logged in)
3. Add dropdown menus for additional navigation options
4. Implement smooth scrolling to page sections

## Usage

The navigation bar is automatically included on all pages. The active page is highlighted with a different background color. Users can navigate between pages by clicking on the navigation links.