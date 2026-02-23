def call() {

    echo "===== Shared Library Build Started ====="

    sh '''
        echo "Simulating application build..."
        mkdir -p build
        echo "Hello from Shared Library" > build/output.txt
        ls -l build
    '''

    echo "===== Shared Library Build Finished ====="
}
