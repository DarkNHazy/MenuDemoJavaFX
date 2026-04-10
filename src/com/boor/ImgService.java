/*
 * Copyright (C) 2026 DarkNHazy <darknhazy74@gmail.com>
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.boor;

import java.io.InputStream;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 *
 * @author DarkNHazy <darknhazy74@gmail.com>
 */
public class ImgService {
    public static Label loadImage(String filePath){
        Image image = new Image(filePath);
        ImageView imgV = new ImageView(image);
        Label imageContainer = new Label();
        imageContainer.setGraphic(imgV);
        return imageContainer;
    }
    
    public static void updateImage(Label imageContainer, String filePath){
        Image image = new Image(filePath);
        ImageView imgV = new ImageView(image);
        imageContainer.setGraphic(imgV);
    }
}
