import os
import re

pom_files = []
for root, dirs, files in os.walk('/Users/nitheeshvellaiyan/Desktop/E-commerce/novacart'):
    for file in files:
        if file == 'pom.xml':
            pom_files.append(os.path.join(root, file))

compiler_plugin_xml = """
			<plugin>
				<groupId>org.apache.maven.plugins</groupId>
				<artifactId>maven-compiler-plugin</artifactId>
				<configuration>
					<annotationProcessorPaths>
						<path>
							<groupId>org.projectlombok</groupId>
							<artifactId>lombok</artifactId>
							<version>1.18.34</version>
						</path>
					</annotationProcessorPaths>
				</configuration>
			</plugin>
"""

for filepath in pom_files:
    with open(filepath, 'r') as f:
        content = f.read()
    
    if '<artifactId>lombok</artifactId>' in content and 'maven-compiler-plugin' not in content:
        # insert after <plugins>
        content = content.replace('<plugins>', '<plugins>' + compiler_plugin_xml)
        with open(filepath, 'w') as f:
            f.write(content)
