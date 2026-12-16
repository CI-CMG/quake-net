package edu.colorado.cires.mgg.quakenet.lambda.cf;


import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.events.CloudFormationCustomResourceEvent;
import java.util.Map;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.lambda.powertools.cloudformation.AbstractCustomResourceHandler;
import software.amazon.lambda.powertools.cloudformation.Response;
import software.amazon.lambda.powertools.cloudformation.Response.Status;


public class EmptyBucketLambda extends AbstractCustomResourceHandler {

  static final Logger LOGGER = LoggerFactory.getLogger(EmptyBucketLambda.class);

  private final S3Client s3 = S3Client.builder().build();

  @Override
  protected Response create(CloudFormationCustomResourceEvent event, Context context) {
    return prepareResponse(context, event.getRequestType());
  }

  @Override
  protected Response update(CloudFormationCustomResourceEvent event, Context context) {
    return prepareResponse(context, event.getRequestType());
  }

  @Override
  protected Response delete(CloudFormationCustomResourceEvent event, Context context) {
    return handleDelete(event, context, event.getRequestType());
  }

  private Response prepareResponse(Context context, String reason) {
    return Response.builder()
      .status(Status.SUCCESS)
      .physicalResourceId(context.getLogStreamName())
      .reason(reason)
      .noEcho(false)
      .build();
  }

  private Response handleDelete(CloudFormationCustomResourceEvent event, Context context, String type) {
    Map<String, Object> properties = event.getResourceProperties();
    String bucketName = Objects.requireNonNull(
      properties.get("bucketName"),
      "bucketName not specified in resource properties"
    ).toString();

    LOGGER.info("Deleting {}", properties);
    BucketDrain.emptyBucket(s3, bucketName);
    LOGGER.info("Deleted {}", properties);
    return prepareResponse(context, type);
  }

}
