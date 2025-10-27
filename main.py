from selenium import webdriver
from selenium.webdriver.chrome.service import Service
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
import time

service = Service(executable_path="chromedriver.exe")
driver = webdriver.Chrome(service=service)

driver.maximize_window()

try:
    driver.get("https://www.saucedemo.com/")
    input_user = driver.find_element(By.ID, "user-name")
    input_user.send_keys("standard_user")

    input_password = driver.find_element(By.ID, "password")
    input_password.send_keys("secret_sauce")

    button = driver.find_element(By.ID, "login-button")
    button.click()

    WebDriverWait(driver, 10).until(EC.url_contains("/inventory.html"))
    time.sleep(5)

    #Assertion checks that the user was redirected to inventory page
    current_url = driver.current_url
    assert "/inventory.html" in current_url, "Login failed"
    print("Test Passed!")

except Exception as e:
    print("Test failed", e)

finally:
    driver.quit()