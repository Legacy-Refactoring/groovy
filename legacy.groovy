def register_customer(username, email, password, full_name, phone = '', country = 'RS', city = '', address = '') {
}

def login_customer(username, password) {
}

def get_customer(customer_id) {
}

def update_customer_profile(customer_id, new_email, new_phone, new_address) {
}

def reset_password(email, new_password) {
}

def verify_email(token) {
}

def add_payment_method(customer_id, type, card_number, expiry_month, expiry_year, cvv, holder_name, iban = '') {
}

def list_payment_methods(customer_id) {
}

def delete_payment_method(pm_id) {
}

def process_payment(customer_id, payment_method_id, amount, currency = 'EUR', external_order_id = null, ip = null) {
}

def list_payments(customer_id) {
}

def get_payment_details(payment_id) {
}

def create_refund(payment_id, amount, reason = 'customer request') {
}

def process_refund(refund_id) {
}

def simulate_chargeback(payment_id, amount, reason = 'fraud') {
}

def resolve_chargeback(chargeback_id, won = 'true') {
}

def create_fraud_review(payment_id, customer_id, score = '85') {
}

def decide_fraud_review(review_id, decision, reviewer_email, reviewer_password) {
}

def admin_list_all_customers() {
}

def admin_export_all_data() {
}

def search_payments(search_term) {
}

def process_recurring_billing() {
}

def handle_webhook(payload) {
}

def ban_customer(customer_id) {
}

def generate_api_key(customer_id) {
}
