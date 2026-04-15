package com.example.demo.endpoint;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.example.demo.*;

@Endpoint
public class ShapeEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/demo";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "circleAreaRequest")
    @ResponsePayload
    public CircleAreaResponse circle(@RequestPayload CircleAreaRequest request) {
        CircleAreaResponse res = new CircleAreaResponse();
        res.setArea(Math.PI * request.getRadius() * request.getRadius());
        return res;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "squareAreaRequest")
    @ResponsePayload
    public SquareAreaResponse square(@RequestPayload SquareAreaRequest request) {
        SquareAreaResponse res = new SquareAreaResponse();
        res.setArea(request.getSide() * request.getSide());
        return res;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "rectangleAreaRequest")
    @ResponsePayload
    public RectangleAreaResponse rectangle(@RequestPayload RectangleAreaRequest request) {
        RectangleAreaResponse res = new RectangleAreaResponse();
        res.setArea(request.getLength() * request.getWidth());
        return res;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "triangleAreaRequest")
    @ResponsePayload
    public TriangleAreaResponse triangle(@RequestPayload TriangleAreaRequest request) {
        TriangleAreaResponse res = new TriangleAreaResponse();
        res.setArea(0.5 * request.getBase() * request.getHeight());
        return res;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "parallelogramAreaRequest")
    @ResponsePayload
    public ParallelogramAreaResponse parallelogram(@RequestPayload ParallelogramAreaRequest request) {
        ParallelogramAreaResponse res = new ParallelogramAreaResponse();
        res.setArea(request.getBase() * request.getHeight());
        return res;
    }
}