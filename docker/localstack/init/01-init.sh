#!/bin/sh
set -e

echo "Creating LocalStack resources..."

awslocal s3 mb s3://currency-snapshots || true
awslocal sqs create-queue --queue-name currency-notifications || true

echo "LocalStack resources ready."
