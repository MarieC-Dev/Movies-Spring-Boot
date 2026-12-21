.PHONY: dc-up dc-down

dc-up:
	docker compose -f src/main/docker/mysql.yml up -d

dc-down:
	docker compose -f src/main/docker/mysql.yml down -v
