package com.image.aiverifier.service;

import ai.djl.ModelException;
import ai.djl.inference.Predictor;
import ai.djl.modality.Classifications;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.ImageFactory;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ModelZoo;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.translate.TranslateException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;

@Service
public class ImageClassificationService {

    public String classifyImage(InputStream imageStream)
            throws IOException, ModelException, TranslateException {

        // Load image
        Image img = ImageFactory.getInstance().fromInputStream(imageStream);

        // Load pretrained ResNet model
        Criteria<Image, Classifications> criteria = Criteria.builder()
                .setTypes(Image.class, Classifications.class)
                .optArtifactId("resnet") // model name
                .optProgress(new ai.djl.training.util.ProgressBar())
                .build();

        try (ZooModel<Image, Classifications> model = ModelZoo.loadModel(criteria);
             Predictor<Image, Classifications> predictor = model.newPredictor()) {

            Classifications classifications = predictor.predict(img);

            // Return the top prediction
            return classifications.topK(1).toString();
        }
    }
}
