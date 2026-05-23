<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>New Submission - PowerApp</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <header class="navbar flex-between">
        <a href="/dashboard" class="navbar-brand">PowerApp</a>
        <ul class="navbar-links">
            <li><a href="/dashboard" class="navbar-link">Dashboard</a></li>
            <li><a href="/user/readings" class="navbar-link">View Readings</a></li>
            <li><a href="/user/add-reading" class="navbar-link active">Add Reading</a></li>
            <li><a href="/logout" class="navbar-link navbar-link-btn btn-danger" style="box-shadow: none;">Logout</a></li>
        </ul>
    </header>

    <main class="container" style="min-height: calc(100vh - 160px); display: flex; flex-direction: column; justify-content: center;">
        <div class="form-box" style="max-width: 550px; margin: 2rem auto;">
            <div class="glass-card">
                <h2>New Meter Reading</h2>
                <p style="text-align: center; color: var(--color-text-secondary); margin-bottom: 2rem; font-size: 0.9rem;">
                    Log your daily consumption values and upload a photo of the meter dial.
                </p>

                <form action="/user/save-reading" method="post" enctype="multipart/form-data">
                    <div class="form-group">
                        <label for="startReading">Start Reading (kWh)</label>
                        <input type="number" step="0.01" min="0" id="startReading" name="startReading" placeholder="Enter starting value" required>
                    </div>

                    <div class="form-group">
                        <label for="endReading">End Reading (kWh)</label>
                        <input type="number" step="0.01" min="0" id="endReading" name="endReading" placeholder="Enter ending value" required>
                    </div>

                    <div class="form-group">
                        <label>Meter Console Image Proof</label>
                        <div class="file-upload-wrapper">
                            <div class="file-upload-btn" id="uploadBtn">
                                <span class="icon">📷</span>
                                <span class="text" id="uploadText">Click or Drag Image to Upload</span>
                                <span class="text" style="font-size: 0.75rem; color: var(--color-text-muted); margin-top: 0.25rem;">(Supports JPG, PNG, GIF up to 10MB)</span>
                            </div>
                            <input type="file" id="image" name="image" accept="image/*" required>
                        </div>
                        <div class="image-preview-container" id="previewContainer">
                            <img id="imagePreview" src="" alt="Meter Preview">
                        </div>
                    </div>

                    <div class="btn-group" style="margin-top: 2rem;">
                        <button type="submit" class="btn btn-primary" style="flex: 2;">Save Reading</button>
                        <a href="/dashboard" class="btn btn-secondary" style="flex: 1;">Cancel</a>
                    </div>
                </form>
            </div>
        </div>
    </main>

    <footer>
        <p>&copy; 2026 PowerApp Inc. All rights reserved.</p>
    </footer>

    <script>
        const fileInput = document.getElementById('image');
        const uploadText = document.getElementById('uploadText');
        const uploadBtn = document.getElementById('uploadBtn');
        const previewContainer = document.getElementById('previewContainer');
        const imagePreview = document.getElementById('imagePreview');

        fileInput.addEventListener('change', function() {
            const file = this.files[0];
            if (file) {
                // Update upload indicator text
                uploadText.textContent = file.name;
                uploadBtn.style.borderColor = 'var(--color-primary)';
                uploadBtn.style.background = 'rgba(6, 182, 212, 0.08)';

                // Render Preview Image
                const reader = new FileReader();
                reader.addEventListener('load', function() {
                    imagePreview.setAttribute('src', this.result);
                    previewContainer.style.display = 'block';
                });
                reader.readAsDataURL(file);
            } else {
                uploadText.textContent = 'Click or Drag Image to Upload';
                uploadBtn.style.borderColor = 'var(--glass-border)';
                uploadBtn.style.background = 'rgba(0, 0, 0, 0.15)';
                previewContainer.style.display = 'none';
                imagePreview.setAttribute('src', '');
            }
        });
    </script>
</body>
</html>