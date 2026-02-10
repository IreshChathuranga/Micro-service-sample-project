# from flask import Flask, jsonify
# import py_eureka_client.eureka_client as eureka_client
#
# app = Flask(__name__)
# PORT = 5000
# # Initialize Eureka Client
# eureka_client.init(
#     eureka_server="http://localhost:8761/eureka/",
#     app_name="customer-service",
#     instance_port=PORT,
#     instance_host="localhost"
# )
#
# @app.route('/api/v1/customer/details')
# def details():
#     return jsonify({"message": "Customer Service (Python) is Running"})
#
# if __name__ == '__main__':
#     app.run(host='0.0.0.0', port=PORT, debug=True)