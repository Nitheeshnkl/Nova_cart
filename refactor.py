import os
import shutil

ROOT_DIR = '/Users/nitheeshvellaiyan/Desktop/E-commerce/novacart'

TEXT_REPLACEMENTS = {
    'com.novacart.gateway': 'com.novacart.gateway',
    'com.novacart.registry': 'com.novacart.registry',
    'com.novacart.auth': 'com.novacart.auth',
    'com.novacart.catalog': 'com.novacart.catalog',
    'com.novacart.purchase': 'com.novacart.purchase',
    'com.novacart.transaction': 'com.novacart.transaction',
    'com.novacart.notification': 'com.novacart.notification',
    'com.novacart.common': 'com.novacart.common',
    'com.novacart': 'com.novacart',

    'novacart-gateway': 'novacart-gateway',
    'novacart-registry': 'novacart-registry',
    'novacart-registry': 'novacart-registry',
    'user-auth-service': 'user-auth-service',
    'catalog-service': 'catalog-service',
    'purchase-service': 'purchase-service',
    'transaction-service': 'transaction-service',
    'notification-service': 'notification-service',

    'gateway': 'gateway',
    'registry': 'registry',
    'auth': 'auth',
    'catalog': 'catalog',
    'purchase': 'purchase',
    'transaction': 'transaction',
    'notification': 'notification',
    'common': 'common',

    'novacart': 'novacart',
    
    # Capitalized service class prefixes where applicable
    'GatewayApplication': 'GatewayApplication',
    'RegistryApplication': 'RegistryApplication',
    'AuthServiceApplication': 'AuthServiceApplication',
    'CatalogServiceApplication': 'CatalogServiceApplication',
    'PurchaseServiceApplication': 'PurchaseServiceApplication',
    'TransactionServiceApplication': 'TransactionServiceApplication',
    'NotificationServiceApplication': 'NotificationServiceApplication'
}

PATH_REPLACEMENTS = {
    'net/javaguides/gateway': 'com/novacart/gateway',
    'net/javaguides/registry': 'com/novacart/registry',
    'net/javaguides/auth': 'com/novacart/auth',
    'net/javaguides/catalog': 'com/novacart/catalog',
    'net/javaguides/purchase': 'com/novacart/purchase',
    'net/javaguides/transaction': 'com/novacart/transaction',
    'net/javaguides/notification': 'com/novacart/notification',
    'net/javaguides/common': 'com/novacart/common',
    'net/javaguides': 'com/novacart',
    
    'GatewayApplication': 'GatewayApplication',
    'RegistryApplication': 'RegistryApplication',
    'AuthServiceApplication': 'AuthServiceApplication',
    'CatalogServiceApplication': 'CatalogServiceApplication',
    'PurchaseServiceApplication': 'PurchaseServiceApplication',
    'TransactionServiceApplication': 'TransactionServiceApplication',
    'NotificationServiceApplication': 'NotificationServiceApplication'
}

def replace_in_file(filepath):
    try:
        with open(filepath, 'r', encoding='utf-8') as f:
            content = f.read()
    except UnicodeDecodeError:
        return # Skip binary files

    new_content = content
    for old_str, new_str in TEXT_REPLACEMENTS.items():
        new_content = new_content.replace(old_str, new_str)
        
    if new_content != content:
        with open(filepath, 'w', encoding='utf-8') as f:
            f.write(new_content)

def rename_paths():
    for root, dirs, files in os.walk(ROOT_DIR, topdown=False):
        for name in files:
            old_path = os.path.join(root, name)
            new_name = name
            for old_str, new_str in PATH_REPLACEMENTS.items():
                if old_str in new_name:
                    new_name = new_name.replace(old_str, new_str)
            if new_name != name:
                new_path = os.path.join(root, new_name)
                os.rename(old_path, new_path)
                
        for name in dirs:
            old_path = os.path.join(root, name)
            new_name = name
            
            # Special case for net/javaguides to com/novacart
            if name == 'javaguides' and os.path.basename(root) == 'net':
                # This needs careful moving
                pass
            else:
                for old_str, new_str in PATH_REPLACEMENTS.items():
                    if old_str in new_name:
                        new_name = new_name.replace(old_str, new_str)
                if new_name != name:
                    new_path = os.path.join(root, new_name)
                    os.rename(old_path, new_path)

def refactor_packages():
    # specifically move net/javaguides/... to com/novacart/...
    # Find all 'net/javaguides' directories and move them to 'com/novacart'
    for root, dirs, files in os.walk(ROOT_DIR, topdown=False):
        if 'net/javaguides' in root.replace(os.sep, '/'):
            # It's better to do this iteratively: first rename javaguides to novacart, then net to com
            pass

    # A more robust way to rename package folders
    for root, dirs, files in os.walk(ROOT_DIR, topdown=False):
        if 'net/javaguides' in root.replace(os.sep, '/'):
            pass

def refactor_net_javaguides():
    for root, dirs, files in os.walk(ROOT_DIR, topdown=False):
        for dir_name in dirs:
            if dir_name == 'javaguides' and os.path.basename(root) == 'net':
                # rename javaguides to novacart
                old_javaguides = os.path.join(root, dir_name)
                new_novacart = os.path.join(root, 'novacart')
                os.rename(old_javaguides, new_novacart)
                
                # now rename net to com
                old_net = root
                new_com = os.path.join(os.path.dirname(root), 'com')
                # But 'com' might exist or might not exist!
                if os.path.exists(new_com):
                    # move novacart into com
                    shutil.move(new_novacart, new_com)
                    # if net is empty, remove it
                    if not os.listdir(old_net):
                        os.rmdir(old_net)
                else:
                    os.rename(old_net, new_com)

def apply_text_replacements():
    for root, dirs, files in os.walk(ROOT_DIR):
        if '.git' in root or '.idea' in root:
            continue
        for name in files:
            if name.endswith('.png') or name.endswith('.jar'):
                continue
            replace_in_file(os.path.join(root, name))

if __name__ == '__main__':
    apply_text_replacements()
    rename_paths()
    refactor_net_javaguides()
    print("Refactoring completed.")
